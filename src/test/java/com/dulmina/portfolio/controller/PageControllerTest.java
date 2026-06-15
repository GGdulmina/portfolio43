package com.dulmina.portfolio.controller;

import com.dulmina.portfolio.model.Project;
import com.dulmina.portfolio.service.ProjectService;
import com.dulmina.portfolio.repository.AcademicRepository;
import com.dulmina.portfolio.repository.ExperienceRepository;
import com.dulmina.portfolio.repository.SkillRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.context.annotation.Import;
import com.dulmina.portfolio.config.SecurityConfig;

@WebMvcTest(PageController.class)
@Import(SecurityConfig.class)
public class PageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    @MockitoBean
    private AcademicRepository academicRepository;

    @MockitoBean
    private ExperienceRepository experienceRepository;

    @MockitoBean
    private SkillRepository skillRepository;

    @Test
    public void testHomePage() throws Exception {
        when(projectService.getFeaturedProjects()).thenReturn(Collections.emptyList());
        when(experienceRepository.findAll()).thenReturn(Collections.emptyList());
        when(skillRepository.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(model().attributeExists("featuredProjects"))
                .andExpect(model().attributeExists("totalProjects"))
                .andExpect(model().attributeExists("experiences"))
                .andExpect(model().attributeExists("skills"));
    }

    @Test
    public void testProjectsPage() throws Exception {
        when(projectService.getAllProjects()).thenReturn(Collections.emptyList());
        when(academicRepository.findAll()).thenReturn(Collections.emptyList());
        when(experienceRepository.findAll()).thenReturn(Collections.emptyList());
        when(skillRepository.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/projects"))
                .andExpect(status().isOk())
                .andExpect(view().name("projects"))
                .andExpect(model().attributeExists("projects"))
                .andExpect(model().attributeExists("academics"))
                .andExpect(model().attributeExists("experiences"))
                .andExpect(model().attributeExists("skills"));
    }

    @Test
    public void testAboutPage() throws Exception {
        when(skillRepository.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/about"))
                .andExpect(status().isOk())
                .andExpect(view().name("about"))
                .andExpect(model().attributeExists("groupedSkills"));
    }

    @Test
    public void testContactPageGet() throws Exception {
        mockMvc.perform(get("/contact"))
                .andExpect(status().isOk())
                .andExpect(view().name("contact"));
    }
}
