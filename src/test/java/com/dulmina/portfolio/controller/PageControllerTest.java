package com.dulmina.portfolio.controller;

import com.dulmina.portfolio.model.Project;
import com.dulmina.portfolio.service.ProjectService;
import com.dulmina.portfolio.repository.ContactMessageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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
    private ContactMessageRepository contactMessageRepository;

    @Test
    public void testHomePage() throws Exception {
        when(projectService.getFeaturedProjects()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(model().attributeExists("featuredProjects"))
                .andExpect(model().attributeExists("totalProjects"));
    }

    @Test
    public void testProjectsPage() throws Exception {
        when(projectService.getAllProjects()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/projects"))
                .andExpect(status().isOk())
                .andExpect(view().name("projects"))
                .andExpect(model().attributeExists("projects"));
    }

    @Test
    public void testAboutPage() throws Exception {
        mockMvc.perform(get("/about"))
                .andExpect(status().isOk())
                .andExpect(view().name("about"));
    }

    @Test
    public void testContactPageGet() throws Exception {
        mockMvc.perform(get("/contact"))
                .andExpect(status().isOk())
                .andExpect(view().name("contact"))
                .andExpect(model().attributeExists("contactForm"));
    }

    @Test
    public void testContactPagePostSuccess() throws Exception {
        mockMvc.perform(post("/contact")
                        .param("name", "John Doe")
                        .param("email", "john@example.com")
                        .param("subject", "Test Subject")
                        .param("message", "This is a valid test message of sufficient length.")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/contact"))
                .andExpect(flash().attributeExists("successMessage"));
    }

    @Test
    public void testContactPagePostFailure() throws Exception {
        mockMvc.perform(post("/contact")
                        .param("name", "")
                        .param("email", "invalid-email")
                        .param("subject", "Sh")
                        .param("message", "")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(view().name("contact"))
                .andExpect(model().hasErrors())
                .andExpect(model().attributeHasFieldErrors("contactForm", "name", "email", "subject", "message"));
    }
}
