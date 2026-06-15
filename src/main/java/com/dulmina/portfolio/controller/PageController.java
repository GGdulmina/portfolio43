package com.dulmina.portfolio.controller;

import com.dulmina.portfolio.model.ContactForm;
import com.dulmina.portfolio.model.ContactMessage;
import com.dulmina.portfolio.repository.ContactMessageRepository;
import com.dulmina.portfolio.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PageController {

    private final ProjectService projectService;
    private final ContactMessageRepository contactMessageRepository;

    public PageController(ProjectService projectService,
                          ContactMessageRepository contactMessageRepository) {
        this.projectService = projectService;
        this.contactMessageRepository = contactMessageRepository;
    }

    @GetMapping("/")
        public String home(Model model) {
            model.addAttribute("currentPage", "home");
            model.addAttribute("featuredProjects", projectService.getFeaturedProjects());
            model.addAttribute("totalProjects", projectService.getAllProjects().size());
            model.addAttribute("projects", projectService.getFeaturedProjects());
            return "home";
    }

    @GetMapping("/projects")
    public String projects(Model model) {
        model.addAttribute("currentPage", "projects");
        model.addAttribute("projects", projectService.getAllProjects());
        return "projects";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("currentPage", "about");
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("currentPage", "contact");

        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "contact";
    }

    @PostMapping("/contact")
    public String handleContactSubmit(@Valid @ModelAttribute("contactForm") ContactForm contactForm,
                                     BindingResult bindingResult,
                                     RedirectAttributes redirectAttributes,
                                     Model model) {
        if (bindingResult.hasErrors()) {
            return "contact";
        }

        // SAVE the message — it will now appear in the admin dashboard
        ContactMessage message = new ContactMessage(
            contactForm.getName(),
            contactForm.getEmail(),
            contactForm.getSubject(),
            contactForm.getMessage()
        );
        contactMessageRepository.save(message);

        redirectAttributes.addFlashAttribute("successMessage",
            "Thank you, " + contactForm.getName() + "! Your message has been received.");
        return "redirect:/contact";
    }

    @GetMapping("/login")
    public String login() {
        // Spring Security handles the POST to /login automatically via
        // loginProcessingUrl("/login") in SecurityConfig.
        // This method only handles the GET — showing the login form.
        return "login";
    }
}