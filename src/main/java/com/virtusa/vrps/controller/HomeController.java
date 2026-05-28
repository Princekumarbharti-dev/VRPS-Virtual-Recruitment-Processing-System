package com.virtusa.vrps.controller;

import com.virtusa.vrps.entity.Application;
import com.virtusa.vrps.entity.Job;
import com.virtusa.vrps.entity.User;
import com.virtusa.vrps.service.ApplicationService;
import com.virtusa.vrps.service.JobService;
import com.virtusa.vrps.service.UserService;
import com.virtusa.vrps.util.URLConstants;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class HomeController {

    private final UserService userService;
    private final ApplicationService applicationService;
    private final JobService jobService;

    private static final String LOGGED_IN_USER = "loggedInUser";
    private static final String LOGIN_VIEW = "login";

    // Constructor injection
    public HomeController(UserService userService, ApplicationService applicationService, JobService jobService) {
        this.userService = userService;
        this.applicationService = applicationService;
        this.jobService = jobService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/jobs")
    public String jobs(@RequestParam(defaultValue = "1") int page,
                       Model model, HttpSession session) {

        List<Job> allJobs = jobService.getAllOpenJobs();
        int pageSize = 5;
        int totalJobs = allJobs.size();
        int totalPages = (int) Math.ceil((double) totalJobs / pageSize);
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, totalJobs);
        List<Job> jobsPage = allJobs.subList(start, end);

        model.addAttribute("jobs", jobsPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);

        User loggedInUser = (User) session.getAttribute(LOGGED_IN_USER);
        if (loggedInUser != null && "HR".equalsIgnoreCase(loggedInUser.getRole())) {
            model.addAttribute("isHR", true);
        }

        return "jobs";
    }

    @GetMapping("/login")
    public String login() {
        return LOGIN_VIEW;
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam("email") String email,
                              @RequestParam("password") String password,
                              HttpSession session,
                              Model model) {

        User user = userService.authenticate(email, password);

        if (user != null) {
            session.setAttribute(LOGGED_IN_USER, user);

            switch (user.getRole()) {
                case "HR":
                    return URLConstants.REDIRECT + URLConstants.HR_DASH;
                case "TECH":
                    return URLConstants.REDIRECT + URLConstants.TECH_DASH;
                case "Candidate":
                    return URLConstants.REDIRECT + URLConstants.CANDIDATE_DASH;
                default:
                    model.addAttribute("error", "Unknown role");
                    return LOGIN_VIEW;
            }
        } else {
            model.addAttribute("error", "Invalid email or password");
            return LOGIN_VIEW;
        }
    }

    @GetMapping("/hr_dashboard")
    public String hrDashboard(Model model, HttpSession session) {
        User loggedInUser = (User) session.getAttribute(LOGGED_IN_USER);

        if (loggedInUser == null || !"HR".equalsIgnoreCase(loggedInUser.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        model.addAttribute(LOGGED_IN_USER, loggedInUser);
        return "hr_dashboard";
    }

    @GetMapping("/candidate_dashboard")
    public String candidateDashboard(Model model, HttpSession session) {
        User loggedInUser = (User) session.getAttribute(LOGGED_IN_USER);

        if (loggedInUser == null || !"Candidate".equalsIgnoreCase(loggedInUser.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        model.addAttribute(LOGGED_IN_USER, loggedInUser);
        model.addAttribute("jobs", jobService.getAllOpenJobs());
        List<Application> appliedJobs = applicationService.getApplicationsByCandidateId(loggedInUser.getId());
        model.addAttribute("appliedJobs", appliedJobs);

        return "candidate_dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return URLConstants.REDIRECT + URLConstants.HOME;
    }
}
