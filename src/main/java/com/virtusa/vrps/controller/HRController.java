package com.virtusa.vrps.controller;

import com.virtusa.vrps.entity.*;
import com.virtusa.vrps.service.*;
import com.virtusa.vrps.util.URLConstants;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/hr")
public class HRController {

    private final JobService jobService;
    private final ApplicationService applicationService;
    private final UserService userService;
    private final StageAssignmentService stageAssignmentService;
    private final LocationService locationService;

    // Constants for repeated literals
    private static final String LOGGED_IN_USER = "loggedInUser";
    private static final String LOCATIONS = "locations";
    private static final String POST_JOB = "postJob";
    private static final String APPLICATION_NOT_FOUND = "Application not found";
    private static final String ERROR = "error";
    private static final String MESSAGE = "message";

    // Constructor injection
    public HRController(JobService jobService,
                        ApplicationService applicationService,
                        UserService userService,
                        StageAssignmentService stageAssignmentService,
                        LocationService locationService) {
        this.jobService = jobService;
        this.applicationService = applicationService;
        this.userService = userService;
        this.stageAssignmentService = stageAssignmentService;
        this.locationService = locationService;
    }

    // HR Dashboard
    @GetMapping("/dashboard")
    public String hrDashboard(HttpSession session, Model model) {
        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }
        model.addAttribute(LOGGED_IN_USER, hr);
        return "hr_dashboard";
    }

    // Post Job Form
    @GetMapping("/postJob")
    public String showPostJobForm(HttpSession session, Model model) {
        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        model.addAttribute("job", new Job());
        model.addAttribute(LOCATIONS, locationService.getAllLocations());
        return POST_JOB;
    }

    // Post Job Submission
    @PostMapping("/postJob")
    public String postJob(@ModelAttribute("job") Job job, HttpSession session, Model model) {
        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        job.setPostedBy(hr.getName());

        String salary = job.getSalary().trim();
        if (!salary.matches("^[1-9]\\d*(LPA|lpa)?$")) {
            model.addAttribute(MESSAGE, "Invalid salary!");
            model.addAttribute(LOCATIONS, locationService.getAllLocations());
            return POST_JOB;
        }

        jobService.postJob(job);
        model.addAttribute(MESSAGE, "Job posted successfully!");
        model.addAttribute(LOCATIONS, locationService.getAllLocations());
        return POST_JOB;
    }

    // Manage Jobs
    @GetMapping("/manageJobs")
    public String manageJobs(Model model, HttpSession session) {
        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        List<Job> jobs = jobService.getAllJobsByHR(hr.getName());
        model.addAttribute("jobs", jobs);
        return "manageJobs";
    }

    // View Candidates
    @GetMapping("/viewCandidates")
    public String viewCandidates(@RequestParam(name = "filter", required = false, defaultValue = "all") String filter,
                                 Model model, HttpSession session) {
        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        List<User> users;
        switch (filter) {
            case "Candidate":
                users = userService.getUserByRole("Candidate");
                break;
            case "HR":
                users = userService.getUserByRole("HR");
                break;
            case "TECH":
                users = userService.getUserByRole("TECH");
                break;
            default:
                users = userService.getAllUsers();
        }

        model.addAttribute("users", users);
        model.addAttribute("filter", filter);
        return "viewCandidates";
    }

    // Review Applications
    @GetMapping("/reviewApplications")
    public String reviewApplications(@RequestParam(name = "jobName", required = false) String jobName,
                                     @RequestParam(name = "status", required = false) String status,
                                     @RequestParam(name = "startDate", required = false) String startDate,
                                     @RequestParam(name = "endDate", required = false) String endDate,
                                     Model model, HttpSession session) throws ParseException {

        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        List<Job> hrJobs = jobService.getAllJobsByHR(hr.getName());
        List<Application> applications = new ArrayList<>();
        for (Job job : hrJobs) {
            applications.addAll(applicationService.getApplicationsByJob(job.getId()));
        }

        if (status != null && !status.trim().isEmpty()) {
            applications.removeIf(app -> !status.equalsIgnoreCase(app.getStatus()));
        }

        if (jobName != null && !jobName.trim().isEmpty()) {
            applications.removeIf(app -> !app.getJob().getTitle().equalsIgnoreCase(jobName));
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if (startDate != null && endDate != null && !startDate.isEmpty() && !endDate.isEmpty()) {
            Date start = sdf.parse(startDate);
            Date end = sdf.parse(endDate);
            applications.removeIf(app -> app.getApplicationDate() == null || app.getApplicationDate().before(start) || app.getApplicationDate().after(end));
        }

        model.addAttribute("applications", applications);
        model.addAttribute("status", status);
        model.addAttribute("jobName", jobName);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        model.addAttribute("hrJobs", hrJobs);
        model.addAttribute("allStatuses", applicationService.getAllDistinctStatuses());

        return "reviewApplications";
    }

    // View single application
    @GetMapping("/application/{id}")
    public String viewApplication(@PathVariable("id") int id, Model model, HttpSession session) {
        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        Application application = applicationService.getApplication(id);
        if (application == null) {
            model.addAttribute(ERROR, APPLICATION_NOT_FOUND);
            return "errorPage";
        }

        model.addAttribute("application", application);
        model.addAttribute("techEmployees", userService.getUserByRole("TECH"));
        model.addAttribute("stageAssignments", stageAssignmentService.getAssignmentsByApplicationId(id));

        return "viewApplication";
    }

    // Assign Stage
    @PostMapping("/application/assign")
    public String assignStageToTech(@RequestParam("applicationId") int applicationId,
                                    @RequestParam("techEmployeeId") int techEmployeeId,
                                    @RequestParam("stageIndex") int stageIndex,
                                    RedirectAttributes redirectAttributes,
                                    HttpSession session) {

        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        Application app = applicationService.getApplication(applicationId);
        if (app == null) {
            redirectAttributes.addFlashAttribute(ERROR, APPLICATION_NOT_FOUND);
            return URLConstants.REDIRECT + URLConstants.HR_DASH;
        }

        StageAssignment exists = stageAssignmentService.getAssignmentByStage(applicationId, stageIndex);
        if (exists != null) {
            redirectAttributes.addFlashAttribute(MESSAGE,
                    "This stage already has an assigned tech employee.");
            return URLConstants.REDIRECT + URLConstants.VIEW_APPLICATION + "/" + applicationId;
        }

        StageAssignment sa = new StageAssignment();
        sa.setApplication(app);
        sa.setStageIndex(stageIndex);
        sa.setTechEmployee(userService.getUserById(techEmployeeId));
        sa.setStatus("IN_PROGRESS");
        sa.setAssignedBy(hr);

        stageAssignmentService.save(sa);

        redirectAttributes.addFlashAttribute(MESSAGE,
                "Assigned Stage " + (stageIndex + 1) + " successfully!");

        return URLConstants.REDIRECT + URLConstants.VIEW_APPLICATION + "/" + applicationId;
    }

    // Final Decision
    @PostMapping("/application/finalDecision")
    public String updateFinalDecision(@RequestParam("applicationId") int applicationId,
                                      @RequestParam("finalStatus") String finalStatus,
                                      RedirectAttributes redirectAttributes,
                                      HttpSession session) {

        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        Application application = applicationService.getApplication(applicationId);
        if (application != null) {
            application.setStatus(finalStatus);
            applicationService.updateApplication(application);
            redirectAttributes.addFlashAttribute(MESSAGE, "Final status updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute(ERROR, APPLICATION_NOT_FOUND);
        }

        return URLConstants.REDIRECT + URLConstants.VIEW_APPLICATION + "/" + applicationId;
    }

    // Disable Job
    @GetMapping("/jobs/disable/{id}")
    public String disableJob(@PathVariable("id") int id, HttpSession session, RedirectAttributes redirectAttributes) {
        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        Job job = jobService.getJobById(id);
        if (job == null) {
            redirectAttributes.addFlashAttribute(ERROR, APPLICATION_NOT_FOUND);
            return URLConstants.REDIRECT + URLConstants.MANAGE_JOBS;
        }

        if (!hr.getName().equals(job.getPostedBy())) {
            redirectAttributes.addFlashAttribute(ERROR, "You are not allowed to disable this job");
            return URLConstants.REDIRECT + URLConstants.MANAGE_JOBS;
        }

        jobService.setJobOpenStatus(id, false);
        redirectAttributes.addFlashAttribute(MESSAGE, "Job disabled successfully");
        return URLConstants.REDIRECT + URLConstants.MANAGE_JOBS;
    }

    // Enable Job
    @GetMapping("/jobs/enable/{id}")
    public String enableJob(@PathVariable("id") int id, HttpSession session, RedirectAttributes redirectAttributes) {
        User hr = (User) session.getAttribute(LOGGED_IN_USER);
        if (hr == null || !"HR".equalsIgnoreCase(hr.getRole())) {
            return URLConstants.REDIRECT + URLConstants.LOGIN;
        }

        Job job = jobService.getJobById(id);
        if (job == null) {
            redirectAttributes.addFlashAttribute(ERROR, APPLICATION_NOT_FOUND);
            return URLConstants.REDIRECT + URLConstants.MANAGE_JOBS;
        }

        if (!hr.getName().equals(job.getPostedBy())) {
            redirectAttributes.addFlashAttribute(ERROR, "You are not allowed to enable this job");
            return URLConstants.REDIRECT + URLConstants.MANAGE_JOBS;
        }

        jobService.setJobOpenStatus(id, true);
        redirectAttributes.addFlashAttribute(MESSAGE, "Job enabled successfully");
        return URLConstants.REDIRECT + URLConstants.MANAGE_JOBS;
    }
}
