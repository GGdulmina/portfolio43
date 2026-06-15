package com.dulmina.portfolio.controller;

import com.dulmina.portfolio.model.Skill;
import com.dulmina.portfolio.repository.AcademicRepository;
import com.dulmina.portfolio.repository.ExperienceRepository;
import com.dulmina.portfolio.repository.SkillRepository;
import com.dulmina.portfolio.repository.CertificateRepository;
import com.dulmina.portfolio.repository.LabPlatformRepository;
import com.dulmina.portfolio.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class PageController {

    private final ProjectService projectService;
    private final AcademicRepository academicRepository;
    private final ExperienceRepository experienceRepository;
    private final SkillRepository skillRepository;
    private final CertificateRepository certificateRepository;
    private final LabPlatformRepository labPlatformRepository;

    public PageController(ProjectService projectService,
                          AcademicRepository academicRepository,
                          ExperienceRepository experienceRepository,
                          SkillRepository skillRepository,
                          CertificateRepository certificateRepository,
                          LabPlatformRepository labPlatformRepository) {
        this.projectService = projectService;
        this.academicRepository = academicRepository;
        this.experienceRepository = experienceRepository;
        this.skillRepository = skillRepository;
        this.certificateRepository = certificateRepository;
        this.labPlatformRepository = labPlatformRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("currentPage", "home");
        model.addAttribute("featuredProjects", projectService.getFeaturedProjects());
        model.addAttribute("totalProjects", projectService.getAllProjects().size());
        model.addAttribute("projects", projectService.getFeaturedProjects());
        model.addAttribute("experiences", experienceRepository.findAll());
        model.addAttribute("skills", skillRepository.findAll());
        return "home";
    }

    @GetMapping("/projects")
    public String projects(Model model) {
        model.addAttribute("currentPage", "projects");
        model.addAttribute("projects", projectService.getAllProjects());
        model.addAttribute("academics", academicRepository.findAll());
        model.addAttribute("experiences", experienceRepository.findAll());
        model.addAttribute("skills", skillRepository.findAll());
        return "projects";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("currentPage", "about");
        List<Skill> allSkills = skillRepository.findAll();
        Map<String, List<Skill>> groupedSkills = allSkills.stream()
            .collect(Collectors.groupingBy(Skill::getCategory, LinkedHashMap::new, Collectors.toList()));
        model.addAttribute("groupedSkills", groupedSkills);
        model.addAttribute("certificates", certificateRepository.findAll());
        model.addAttribute("labPlatforms", labPlatformRepository.findAll());
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("currentPage", "contact");
        return "contact";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}