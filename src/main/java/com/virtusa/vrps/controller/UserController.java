package com.virtusa.vrps.controller;

import com.virtusa.vrps.dao.HREmployeeDAO;
import com.virtusa.vrps.dao.RoleDAO;
import com.virtusa.vrps.dao.TechEmployeeDAO;
import com.virtusa.vrps.dao.UserDAO;
import com.virtusa.vrps.entity.HREmployee;
import com.virtusa.vrps.entity.Role;
import com.virtusa.vrps.entity.TechEmployee;
import com.virtusa.vrps.entity.User;
import com.virtusa.vrps.util.URLConstants;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class UserController {

    private final UserDAO userDAO;
    private final RoleDAO roleDAO;
    private final HREmployeeDAO hrEmployeeDAO;
    private final TechEmployeeDAO techEmployeeDAO;


    private static final String ERROR = "error";

    public UserController(UserDAO userDAO,
                          RoleDAO roleDAO,
                          HREmployeeDAO hrEmployeeDAO,
                          TechEmployeeDAO techEmployeeDAO) {
        this.userDAO = userDAO;
        this.roleDAO = roleDAO;
        this.hrEmployeeDAO = hrEmployeeDAO;
        this.techEmployeeDAO = techEmployeeDAO;

    }

    @GetMapping("/register")
    public ModelAndView showRegisterForm() {
        ModelAndView mv = new ModelAndView("register");
        mv.addObject("roles", roleDAO.getAllRoles());
        return mv;
    }

    @PostMapping("/register")
    public ModelAndView registerUser(@RequestParam String name,
                                     @RequestParam String email,
                                     @RequestParam String password,
                                     @RequestParam String role,
                                     @RequestParam(required = false) String employeeId,
                                     RedirectAttributes redirectAttributes) {

        List<Role> roles = roleDAO.getAllRoles();
        ModelAndView mv = new ModelAndView("register");
        mv.addObject("roles", roles);

        // 1. Common validations
        if (userDAO.getUserByEmail(email) != null) {
            return addError(mv, "This email address is already registered.");
        }

        if (!isRoleValid(role, roles)) {
            return addError(mv, "Invalid role selected.");
        }

        // 2. Role-specific validations
        switch (role.toUpperCase()) {
            case "HR" -> {
                HREmployee hr = validateHR(employeeId, email);
                if (hr == null) return addError(mv, "Invalid HR Employee ID or Email!");
            }
            case "TECH" -> {
                TechEmployee tech = validateTech(employeeId, email);
                if (tech == null) return addError(mv, "Invalid Technical Employee ID or Email!");
            }
            case "CANDIDATE" -> {
                String candidateError = validateCandidate(email);
                if (candidateError != null) return addError(mv, candidateError);
            }
        }

        // 3. Save user
        User newUser = new User(name, email, password, role);
        userDAO.saveUser(newUser);

        redirectAttributes.addFlashAttribute("message", "Registration successful! Please log in.");
        return new ModelAndView(URLConstants.REDIRECT + URLConstants.LOGIN);
    }

    // ---------------- Helper Methods ----------------

    private boolean isRoleValid(String role, List<Role> roles) {
        return roles.stream().anyMatch(r -> r.getRoleName().equalsIgnoreCase(role));
    }

    private HREmployee validateHR(String employeeId, String email) {
        if (employeeId == null || employeeId.trim().isEmpty()) return null;
        return hrEmployeeDAO.validateHREmployee(employeeId, email);
    }

    private TechEmployee validateTech(String employeeId, String email) {
        if (employeeId == null || employeeId.trim().isEmpty()) return null;
        return techEmployeeDAO.validateTechEmployee(employeeId, email);
    }

    private String validateCandidate(String email) {
        if (email.toLowerCase().endsWith("@virtusa.com")) {
            return "Candidates cannot use Virtusa company email.";
        }
        String pattern = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
        if (!email.matches(pattern)) return "Invalid email format.";
        return null;
    }

    private ModelAndView addError(ModelAndView mv, String errorMsg) {
        mv.addObject(ERROR, errorMsg);
        return mv;
    }
}
