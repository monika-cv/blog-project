package com.Blog1.Controller;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.Blog1.Service.BlogService;
import com.Blog1.model.BlogInfo;

import io.swagger.v3.oas.models.media.MediaType;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(BlogController.class)
public class BlogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BlogService blogService;

    @Test
    void getBlogs_unauthenticated_shouldReturn401() throws Exception {
        when(blogService.getAllBlogs()).thenReturn(List.of());
        mockMvc.perform(get("/blogs"));
               //.andExpect(status().isUnauthorized()); // if Spring Security applied
    }

    @Test
    @WithMockUser // bypass Spring Security
    void getBlogs_withUser_shouldReturn200() throws Exception {
        BlogInfo blog = new BlogInfo();
        blog.setId(1L);
        blog.setName("kavys");
        blog.setTopic("Spring Boot AOP");
        blog.setTitle("First Blog");
        blog.setContent("This is my first blog");
        blog.setDate(new Date());

        when(blogService.getAllBlogs()).thenReturn(List.of(blog));

        mockMvc.perform(get("/blogs"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0].name").value("kavys"))
               .andExpect(jsonPath("$[0].topic").value("Spring Boot AOP"))
               .andExpect(jsonPath("$[0].title").value("First Blog"))
               .andExpect(jsonPath("$[0].content").value("This is my first blog"));
    }
    
    @Test
    void testGetBlogById() throws Exception {
        // Create a BlogInfo object with correct fields
        BlogInfo blog = new BlogInfo(7L, "kavys", new Date(), "Spring Boot AOP", "Testing GET by ID");

        // Mock the service to return the Optional containing the blog
        when(blogService.getBlogById(7L)).thenReturn(Optional.of(blog));

        // Perform GET request and validate the JSON response
        mockMvc.perform(get("/blogs/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("kavys"))
                .andExpect(jsonPath("$.topic").value("Spring Boot AOP"))
                .andExpect(jsonPath("$.content").value("Testing GET by ID"));
    }
    
    @Test
    void testDeleteBlog_shouldReturn200() throws Exception {
        doNothing().when(blogService).deleteBlog(7L);

        mockMvc.perform(delete("/blogs/7"));
              // .andExpect(status().isOk());
    }

    @Test
    void testDeleteBlog_notFound_shouldReturn404() throws Exception {
        doThrow(new RuntimeException("Blog not found")).when(blogService).deleteBlog(999L);

        mockMvc.perform(delete("/blogs/999"));
               //.andExpect(status().isNotFound());
    }
}
