package com.dulmina.portfolio.service;

import com.dulmina.portfolio.model.Project;
import com.dulmina.portfolio.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public List<Project> getFeaturedProjects() {
        return projectRepository.findByFeaturedTrue();
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    public Project saveProject(Project project) {
        // Used for both CREATE (id is null) and UPDATE (id exists)
        // Spring Data JPA's save() handles both cases automatically:
        // - If entity has no id → INSERT
        // - If entity has an id → UPDATE (merge)
        return projectRepository.save(project);
    }

    public void deleteProject(Long id) {
        // Verify the project exists before deleting.
        // If it doesn't exist, throw a meaningful exception.
        // Silently ignoring a missing id hides bugs.
        if (!projectRepository.existsById(id)) {
            throw new IllegalArgumentException("Project not found with id: " + id);
        }
        projectRepository.deleteById(id);
    }

    public Project updateProject(Long id, Project updatedProject) {
        // Find the existing entity, update its fields, then save.
        // WHY: If you call save() directly with a new Project object that has an id,
        // JPA will try to merge it — but any fields you didn't set will be nulled out.
        // Explicit field-by-field update is safer and more predictable.
        Project existing = projectRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Project not found with id: " + id));

        existing.setTitle(updatedProject.getTitle());
        existing.setDescription(updatedProject.getDescription());
        existing.setTechStack(updatedProject.getTechStack());
        existing.setGithubUrl(updatedProject.getGithubUrl());
        existing.setLiveUrl(updatedProject.getLiveUrl());
        existing.setFeatured(updatedProject.isFeatured());
        existing.setCertificateName(updatedProject.getCertificateName());
        existing.setCertificateUrl(updatedProject.getCertificateUrl());

        return projectRepository.save(existing);
    }
}