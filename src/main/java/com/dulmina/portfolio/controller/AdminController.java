package com.dulmina.portfolio.controller;

import com.dulmina.portfolio.model.ContactMessage;
import com.dulmina.portfolio.model.Project;
import com.dulmina.portfolio.repository.ContactMessageRepository;
import com.dulmina.portfolio.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProjectService projectService;
    private final ContactMessageRepository contactMessageRepository;

    public AdminController(ProjectService projectService,
                           ContactMessageRepository contactMessageRepository) {
        this.projectService = projectService;
        this.contactMessageRepository = contactMessageRepository;
    }

    // ===== DASHBOARD =====

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalProjects", projectService.getAllProjects().size());
        model.addAttribute("totalMessages", contactMessageRepository.count());
        model.addAttribute("unreadMessages", contactMessageRepository.countByReadFalse());
        model.addAttribute("recentMessages",
            contactMessageRepository.findAllByOrderByReceivedAtDesc()
                .stream().limit(5).toList()
        );
        return "admin/dashboard";
    }

    // ===== PROJECT MANAGEMENT =====

    @GetMapping("/projects")
    public String listProjects(Model model) {
        model.addAttribute("projects", projectService.getAllProjects());
        return "admin/projects";
    }

    @GetMapping("/projects/new")
    public String newProjectForm(Model model) {
        model.addAttribute("project", new Project());
        model.addAttribute("formAction", "/admin/projects/save");
        model.addAttribute("pageTitle", "Add New Project");
        return "admin/project-form";
    }

    @GetMapping("/projects/edit/{id}")
    public String editProjectForm(@PathVariable Long id, Model model) {
        Project project = projectService.getProjectById(id)
            .orElseThrow(() -> new IllegalArgumentException("Project not found: " + id));
        model.addAttribute("project", project);
        model.addAttribute("formAction", "/admin/projects/update/" + id);
        model.addAttribute("pageTitle", "Edit Project");
        return "admin/project-form";
    }

    @PostMapping("/projects/save")
    public String saveProject(@Valid @ModelAttribute("project") Project project,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/projects/save");
            model.addAttribute("pageTitle", "Add New Project");
            return "admin/project-form";
        }
        projectService.saveProject(project);
        redirectAttributes.addFlashAttribute("successMessage", "Project saved successfully.");
        return "redirect:/admin/projects";
    }

    @PostMapping("/projects/update/{id}")
    public String updateProject(@PathVariable Long id,
                                @Valid @ModelAttribute("project") Project project,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/projects/update/" + id);
            model.addAttribute("pageTitle", "Edit Project");
            return "admin/project-form";
        }
        projectService.updateProject(id, project);
        redirectAttributes.addFlashAttribute("successMessage", "Project updated successfully.");
        return "redirect:/admin/projects";
    }

    @PostMapping("/projects/delete/{id}")
    public String deleteProject(@PathVariable Long id,
                                RedirectAttributes redirectAttributes) {
        projectService.deleteProject(id);
        redirectAttributes.addFlashAttribute("successMessage", "Project deleted.");
        return "redirect:/admin/projects";
    }

    // ===== MESSAGE MANAGEMENT =====

    @GetMapping("/messages")
    public String listMessages(Model model) {
        List<ContactMessage> messages =
            contactMessageRepository.findAllByOrderByReceivedAtDesc();
        model.addAttribute("messages", messages);
        model.addAttribute("unreadCount", contactMessageRepository.countByReadFalse());
        return "admin/messages";
    }

    @PostMapping("/messages/read/{id}")
    public String markAsRead(@PathVariable Long id,
                             RedirectAttributes redirectAttributes) {
        contactMessageRepository.findById(id).ifPresent(msg -> {
            msg.setRead(true);
            contactMessageRepository.save(msg);
        });
        return "redirect:/admin/messages";
    }

    @PostMapping("/messages/delete/{id}")
    public String deleteMessage(@PathVariable Long id,
                                RedirectAttributes redirectAttributes) {
        contactMessageRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Message deleted.");
        return "redirect:/admin/messages";
    }
}
