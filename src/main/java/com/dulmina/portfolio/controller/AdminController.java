package com.dulmina.portfolio.controller;

import com.dulmina.portfolio.model.Academic;
import com.dulmina.portfolio.model.Experience;
import com.dulmina.portfolio.model.Skill;
import com.dulmina.portfolio.model.Project;
import com.dulmina.portfolio.model.Certificate;
import com.dulmina.portfolio.model.LabPlatform;
import com.dulmina.portfolio.repository.AcademicRepository;
import com.dulmina.portfolio.repository.ExperienceRepository;
import com.dulmina.portfolio.repository.SkillRepository;
import com.dulmina.portfolio.repository.CertificateRepository;
import com.dulmina.portfolio.repository.LabPlatformRepository;
import com.dulmina.portfolio.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProjectService projectService;
    private final AcademicRepository academicRepository;
    private final ExperienceRepository experienceRepository;
    private final SkillRepository skillRepository;
    private final CertificateRepository certificateRepository;
    private final LabPlatformRepository labPlatformRepository;

    public AdminController(ProjectService projectService,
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

    // ===== DASHBOARD =====

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalProjects", projectService.getAllProjects().size());
        model.addAttribute("totalAcademics", academicRepository.count());
        model.addAttribute("totalExperiences", experienceRepository.count());
        model.addAttribute("totalSkills", skillRepository.count());
        model.addAttribute("totalCertificates", certificateRepository.count());
        model.addAttribute("totalLabPlatforms", labPlatformRepository.count());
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

    // ===== ACADEMIC MANAGEMENT =====

    @GetMapping("/academics")
    public String listAcademics(Model model) {
        model.addAttribute("academics", academicRepository.findAll());
        return "admin/academics";
    }

    @GetMapping("/academics/new")
    public String newAcademicForm(Model model) {
        model.addAttribute("academic", new Academic());
        model.addAttribute("formAction", "/admin/academics/save");
        model.addAttribute("pageTitle", "Add Academic Work");
        return "admin/academic-form";
    }

    @GetMapping("/academics/edit/{id}")
    public String editAcademicForm(@PathVariable Long id, Model model) {
        Academic academic = academicRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Academic entry not found: " + id));
        model.addAttribute("academic", academic);
        model.addAttribute("formAction", "/admin/academics/update/" + id);
        model.addAttribute("pageTitle", "Edit Academic Work");
        return "admin/academic-form";
    }

    @PostMapping("/academics/save")
    public String saveAcademic(@Valid @ModelAttribute("academic") Academic academic,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/academics/save");
            model.addAttribute("pageTitle", "Add Academic Work");
            return "admin/academic-form";
        }
        academicRepository.save(academic);
        redirectAttributes.addFlashAttribute("successMessage", "Academic work saved successfully.");
        return "redirect:/admin/academics";
    }

    @PostMapping("/academics/update/{id}")
    public String updateAcademic(@PathVariable Long id,
                                 @Valid @ModelAttribute("academic") Academic academic,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/academics/update/" + id);
            model.addAttribute("pageTitle", "Edit Academic Work");
            return "admin/academic-form";
        }
        Academic existing = academicRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Academic entry not found: " + id));
        existing.setTitle(academic.getTitle());
        existing.setDescription(academic.getDescription());
        existing.setInstitution(academic.getInstitution());
        existing.setYear(academic.getYear());
        existing.setField(academic.getField());
        existing.setType(academic.getType());
        existing.setTags(academic.getTags());
        existing.setLink(academic.getLink());
        academicRepository.save(existing);
        redirectAttributes.addFlashAttribute("successMessage", "Academic work updated successfully.");
        return "redirect:/admin/academics";
    }

    @PostMapping("/academics/delete/{id}")
    public String deleteAcademic(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        academicRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Academic work deleted.");
        return "redirect:/admin/academics";
    }

    // ===== EXPERIENCE MANAGEMENT =====

    @GetMapping("/experiences")
    public String listExperiences(Model model) {
        model.addAttribute("experiences", experienceRepository.findAll());
        return "admin/experiences";
    }

    @GetMapping("/experiences/new")
    public String newExperienceForm(Model model) {
        model.addAttribute("experience", new Experience());
        model.addAttribute("formAction", "/admin/experiences/save");
        model.addAttribute("pageTitle", "Add Experience");
        return "admin/experience-form";
    }

    @GetMapping("/experiences/edit/{id}")
    public String editExperienceForm(@PathVariable Long id, Model model) {
        Experience experience = experienceRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Experience not found: " + id));
        model.addAttribute("experience", experience);
        model.addAttribute("formAction", "/admin/experiences/update/" + id);
        model.addAttribute("pageTitle", "Edit Experience");
        return "admin/experience-form";
    }

    @PostMapping("/experiences/save")
    public String saveExperience(@Valid @ModelAttribute("experience") Experience experience,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/experiences/save");
            model.addAttribute("pageTitle", "Add Experience");
            return "admin/experience-form";
        }
        experienceRepository.save(experience);
        redirectAttributes.addFlashAttribute("successMessage", "Experience saved successfully.");
        return "redirect:/admin/experiences";
    }

    @PostMapping("/experiences/update/{id}")
    public String updateExperience(@PathVariable Long id,
                                 @Valid @ModelAttribute("experience") Experience experience,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/experiences/update/" + id);
            model.addAttribute("pageTitle", "Edit Experience");
            return "admin/experience-form";
        }
        Experience existing = experienceRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Experience not found: " + id));
        existing.setRole(experience.getRole());
        existing.setCompany(experience.getCompany());
        existing.setDuration(experience.getDuration());
        existing.setDescription(experience.getDescription());
        experienceRepository.save(existing);
        redirectAttributes.addFlashAttribute("successMessage", "Experience updated successfully.");
        return "redirect:/admin/experiences";
    }

    @PostMapping("/experiences/delete/{id}")
    public String deleteExperience(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        experienceRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Experience deleted.");
        return "redirect:/admin/experiences";
    }

    // ===== SKILL MANAGEMENT =====

    @GetMapping("/skills")
    public String listSkills(Model model) {
        model.addAttribute("skills", skillRepository.findAll());
        return "admin/skills";
    }

    @GetMapping("/skills/new")
    public String newSkillForm(Model model) {
        model.addAttribute("skill", new Skill());
        model.addAttribute("formAction", "/admin/skills/save");
        model.addAttribute("pageTitle", "Add Skill");
        return "admin/skill-form";
    }

    @GetMapping("/skills/edit/{id}")
    public String editSkillForm(@PathVariable Long id, Model model) {
        Skill skill = skillRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Skill not found: " + id));
        model.addAttribute("skill", skill);
        model.addAttribute("formAction", "/admin/skills/update/" + id);
        model.addAttribute("pageTitle", "Edit Skill");
        return "admin/skill-form";
    }

    @PostMapping("/skills/save")
    public String saveSkill(@Valid @ModelAttribute("skill") Skill skill,
                            BindingResult bindingResult,
                            RedirectAttributes redirectAttributes,
                            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/skills/save");
            model.addAttribute("pageTitle", "Add Skill");
            return "admin/skill-form";
        }
        skillRepository.save(skill);
        redirectAttributes.addFlashAttribute("successMessage", "Skill saved successfully.");
        return "redirect:/admin/skills";
    }

    @PostMapping("/skills/update/{id}")
    public String updateSkill(@PathVariable Long id,
                              @Valid @ModelAttribute("skill") Skill skill,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/skills/update/" + id);
            model.addAttribute("pageTitle", "Edit Skill");
            return "admin/skill-form";
        }
        Skill existing = skillRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Skill not found: " + id));
        existing.setName(skill.getName());
        existing.setCategory(skill.getCategory());
        existing.setIconClass(skill.getIconClass());
        skillRepository.save(existing);
        redirectAttributes.addFlashAttribute("successMessage", "Skill updated successfully.");
        return "redirect:/admin/skills";
    }

    @PostMapping("/skills/delete/{id}")
    public String deleteSkill(@PathVariable Long id,
                              RedirectAttributes redirectAttributes) {
        skillRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Skill deleted.");
        return "redirect:/admin/skills";
    }

    // ===== CERTIFICATE MANAGEMENT =====

    @GetMapping("/certificates")
    public String listCertificates(Model model) {
        model.addAttribute("certificates", certificateRepository.findAll());
        return "admin/certificates";
    }

    @GetMapping("/certificates/new")
    public String newCertificateForm(Model model) {
        model.addAttribute("certificate", new Certificate());
        model.addAttribute("formAction", "/admin/certificates/save");
        model.addAttribute("pageTitle", "Add New Certificate");
        return "admin/certificate-form";
    }

    @GetMapping("/certificates/edit/{id}")
    public String editCertificateForm(@PathVariable Long id, Model model) {
        Certificate certificate = certificateRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Certificate not found: " + id));
        model.addAttribute("certificate", certificate);
        model.addAttribute("formAction", "/admin/certificates/update/" + id);
        model.addAttribute("pageTitle", "Edit Certificate");
        return "admin/certificate-form";
    }

    @PostMapping("/certificates/save")
    public String saveCertificate(@Valid @ModelAttribute("certificate") Certificate certificate,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/certificates/save");
            model.addAttribute("pageTitle", "Add New Certificate");
            return "admin/certificate-form";
        }
        certificateRepository.save(certificate);
        redirectAttributes.addFlashAttribute("successMessage", "Certificate saved successfully.");
        return "redirect:/admin/certificates";
    }

    @PostMapping("/certificates/update/{id}")
    public String updateCertificate(@PathVariable Long id,
                                    @Valid @ModelAttribute("certificate") Certificate certificate,
                                    BindingResult bindingResult,
                                    RedirectAttributes redirectAttributes,
                                    Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/certificates/update/" + id);
            model.addAttribute("pageTitle", "Edit Certificate");
            return "admin/certificate-form";
        }
        Certificate existing = certificateRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Certificate not found: " + id));
        existing.setTitle(certificate.getTitle());
        existing.setIssuer(certificate.getIssuer());
        existing.setStatus(certificate.getStatus());
        existing.setVerificationUrl(certificate.getVerificationUrl());
        certificateRepository.save(existing);
        redirectAttributes.addFlashAttribute("successMessage", "Certificate updated successfully.");
        return "redirect:/admin/certificates";
    }

    @PostMapping("/certificates/delete/{id}")
    public String deleteCertificate(@PathVariable Long id,
                                    RedirectAttributes redirectAttributes) {
        certificateRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Certificate deleted.");
        return "redirect:/admin/certificates";
    }

    // ===== LAB PLATFORM MANAGEMENT =====

    @GetMapping("/lab-platforms")
    public String listLabPlatforms(Model model) {
        model.addAttribute("labPlatforms", labPlatformRepository.findAll());
        return "admin/lab-platforms";
    }

    @GetMapping("/lab-platforms/new")
    public String newLabPlatformForm(Model model) {
        model.addAttribute("labPlatform", new LabPlatform());
        model.addAttribute("formAction", "/admin/lab-platforms/save");
        model.addAttribute("pageTitle", "Add New Lab Platform");
        return "admin/lab-platform-form";
    }

    @GetMapping("/lab-platforms/edit/{id}")
    public String editLabPlatformForm(@PathVariable Long id, Model model) {
        LabPlatform labPlatform = labPlatformRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Lab platform not found: " + id));
        model.addAttribute("labPlatform", labPlatform);
        model.addAttribute("formAction", "/admin/lab-platforms/update/" + id);
        model.addAttribute("pageTitle", "Edit Lab Platform");
        return "admin/lab-platform-form";
    }

    @PostMapping("/lab-platforms/save")
    public String saveLabPlatform(@Valid @ModelAttribute("labPlatform") LabPlatform labPlatform,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/lab-platforms/save");
            model.addAttribute("pageTitle", "Add New Lab Platform");
            return "admin/lab-platform-form";
        }
        labPlatformRepository.save(labPlatform);
        redirectAttributes.addFlashAttribute("successMessage", "Lab platform saved successfully.");
        return "redirect:/admin/lab-platforms";
    }

    @PostMapping("/lab-platforms/update/{id}")
    public String updateLabPlatform(@PathVariable Long id,
                                    @Valid @ModelAttribute("labPlatform") LabPlatform labPlatform,
                                    BindingResult bindingResult,
                                    RedirectAttributes redirectAttributes,
                                    Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/admin/lab-platforms/update/" + id);
            model.addAttribute("pageTitle", "Edit Lab Platform");
            return "admin/lab-platform-form";
        }
        LabPlatform existing = labPlatformRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Lab platform not found: " + id));
        existing.setName(labPlatform.getName());
        existing.setProfileUrl(labPlatform.getProfileUrl());
        existing.setProgress(labPlatform.getProgress());
        existing.setIconClass(labPlatform.getIconClass());
        labPlatformRepository.save(existing);
        redirectAttributes.addFlashAttribute("successMessage", "Lab platform updated successfully.");
        return "redirect:/admin/lab-platforms";
    }

    @PostMapping("/lab-platforms/delete/{id}")
    public String deleteLabPlatform(@PathVariable Long id,
                                    RedirectAttributes redirectAttributes) {
        labPlatformRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Lab platform deleted.");
        return "redirect:/admin/lab-platforms";
    }
}
