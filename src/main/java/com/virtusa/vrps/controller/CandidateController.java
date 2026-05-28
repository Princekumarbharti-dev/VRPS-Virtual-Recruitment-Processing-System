package com.virtusa.vrps.controller;

import com.virtusa.vrps.entity.Application;
import com.virtusa.vrps.entity.Job;
import com.virtusa.vrps.entity.User;
import com.virtusa.vrps.service.ApplicationService;
import com.virtusa.vrps.service.JobService;
import com.virtusa.vrps.util.URLConstants;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/candidates")
public class CandidateController {


    private final JobService jobService;
    private final ApplicationService applicationService;

    private static final String LOGGED_IN_USER = "loggedInUser";
    private static final String ROLE_CANDIDATE = "Candidate";

    // Constructor injection
    public CandidateController( JobService jobService, ApplicationService applicationService) {

        this.jobService = jobService;
        this.applicationService = applicationService;
    }

    // Candidate dashboard
    @GetMapping("/dashboard")
    public String candidateDashboard(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute(LOGGED_IN_USER);

        if (loggedInUser == null || !ROLE_CANDIDATE.equalsIgnoreCase(loggedInUser.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        model.addAttribute(LOGGED_IN_USER, loggedInUser);
        model.addAttribute("jobs", jobService.getAllOpenJobs());
        model.addAttribute("appliedJobs",
                applicationService.getApplicationsByCandidateId(loggedInUser.getId()));

        return "candidate_dashboard";
    }

    // Show Apply page
    @GetMapping("/apply-page")
    public String showApplyPage(@RequestParam int jobId, HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute(LOGGED_IN_USER);
        if (loggedInUser == null || !ROLE_CANDIDATE.equalsIgnoreCase(loggedInUser.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        model.addAttribute(LOGGED_IN_USER, loggedInUser);
        model.addAttribute("job", jobService.getJobById(jobId));
        model.addAttribute("application", new Application());
        return "applyJob";
    }

    // Apply for a job
    @PostMapping("/apply")
    public String applyJob(@ModelAttribute("application") Application application,
                           @RequestParam("jobId") int jobId,
                           @RequestParam(value = "skills", required = false) String[] skills,
                           HttpSession session) {

        User loggedInUser = (User) session.getAttribute(LOGGED_IN_USER);

        if (loggedInUser == null || !ROLE_CANDIDATE.equalsIgnoreCase(loggedInUser.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        Job job = jobService.getJobById(jobId);
        application.setJob(job);
        application.setCandidate(loggedInUser);
        application.setStatus("Pending");

        if (skills != null && skills.length > 0) {
            application.setSkills(String.join(", ", skills));
        }

        applicationService.apply(application);

        return URLConstants.REDIRECT + URLConstants.CANDIDATE_DASH;
    }
}
