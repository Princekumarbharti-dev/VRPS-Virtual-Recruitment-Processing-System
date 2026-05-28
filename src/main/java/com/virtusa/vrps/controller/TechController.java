package com.virtusa.vrps.controller;

import com.virtusa.vrps.entity.Application;
import com.virtusa.vrps.entity.StageAssignment;
import com.virtusa.vrps.entity.User;
import com.virtusa.vrps.service.ApplicationService;
import com.virtusa.vrps.service.StageAssignmentService;
import com.virtusa.vrps.util.URLConstants;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/tech")
public class TechController {

    private final ApplicationService applicationService;
    private final StageAssignmentService stageAssignmentService;

    // Constants for repeated literals
    private static final String LOGGED_IN_USER = "loggedInUser";
    private static final String IN_PROGRESS = "IN_PROGRESS";

    // Constructor injection
    public TechController(ApplicationService applicationService,
                          StageAssignmentService stageAssignmentService) {
        this.applicationService = applicationService;
        this.stageAssignmentService = stageAssignmentService;
    }

    // Tech Dashboard
    @GetMapping("/dashboard")
    public String techDashboard(Model model, HttpSession session) {
        User user = (User) session.getAttribute(LOGGED_IN_USER);
        if (user == null || !"TECH".equalsIgnoreCase(user.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        List<StageAssignment> assignments = stageAssignmentService.getAssignmentsByTechEmployeeId(user.getId());
        assignments.sort(Comparator.comparingInt(StageAssignment::getStageIndex));

        model.addAttribute("assignments", assignments);
        model.addAttribute(LOGGED_IN_USER, user);
        return "tech_dashboard";
    }

    // Review single application
    @GetMapping("/application/{id}")
    public String techReviewForm(@PathVariable int id, Model model, HttpSession session) {
        User user = (User) session.getAttribute(LOGGED_IN_USER);
        if (user == null || !"TECH".equalsIgnoreCase(user.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        Application app = applicationService.getApplication(id);
        if (app == null) return URLConstants.REDIRECT + URLConstants.TECH_DASH;

        List<StageAssignment> assignments = stageAssignmentService.getAssignmentsByApplicationId(id);
        assignments.sort(Comparator.comparingInt(StageAssignment::getStageIndex));

        StageAssignment myAssignment = assignments.stream()
                .filter(sa -> sa.getTechEmployee().getId() == user.getId()
                        && IN_PROGRESS.equalsIgnoreCase(sa.getStatus().trim()))
                .findFirst()
                .orElse(null);

        List<String> allStatuses = List.of(IN_PROGRESS, "Qualified", "Disqualified");

        model.addAttribute("application", app);
        model.addAttribute("assignments", assignments);
        model.addAttribute("myAssignment", myAssignment);
        model.addAttribute("allStatuses", allStatuses);

        return "techReviewApplication";
    }

    // Update stage status
    @PostMapping("/application/update")
    public String updateStage(@RequestParam int assignmentId,
                              @RequestParam String stageStatus,
                              @RequestParam String stageReview,
                              HttpSession session) {

        User user = (User) session.getAttribute(LOGGED_IN_USER);
        if (user == null || !"TECH".equalsIgnoreCase(user.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        StageAssignment sa = stageAssignmentService.getById(assignmentId);

        if (sa != null && sa.getTechEmployee().getId() == user.getId()
                && IN_PROGRESS.equalsIgnoreCase(sa.getStatus().trim())) {
            sa.setStatus(stageStatus.trim());
            sa.setReviewComments(stageReview.trim());
            stageAssignmentService.save(sa);

            Application app = sa.getApplication();
            app.setStatus("Stage " + (sa.getStageIndex() + 1) + " " + stageStatus.trim());
            applicationService.updateApplication(app);
        }

        return URLConstants.REDIRECT + URLConstants.TECH_DASH;
    }
}
