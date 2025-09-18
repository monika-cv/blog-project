package com.Blog1.Service;

import com.Blog1.Repository.BlogRepository;
import com.Blog1.model.BlogInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BlogServiceTest {

    @Mock
    private BlogRepository repo;

    @InjectMocks
    private BlogService blogService;

    @Test
    void whenGetAll_thenReturnList() {
        BlogInfo blog = new BlogInfo();
        blog.setId(1L);
        blog.setName("Adithi");
        blog.setTopic("Spring Boot Testing");
        blog.setTitle("Test Blog");
        blog.setContent("This is a test blog");
        blog.setDate(new Date());

        when(repo.findAll()).thenReturn(List.of(blog));

        List<BlogInfo> result = blogService.getAllBlogs();

        assertFalse(result.isEmpty());
        assert(result.get(0).getName().equals("Adithi"));

        verify(repo).findAll();
    }

    // Additional tests can be added for addBlog, updateBlog, deleteBlog, getBlogById
    
    @Test
    void testGetBlogById() {
    	BlogInfo blog = new BlogInfo(7L, "kavys", new Date(), "Spring Boot AOP", "Testing GET by ID");

        // Mock repo behavior
        when(repo.findById(7L)).thenReturn(Optional.of(blog));

        // Call service
        Optional<BlogInfo> foundBlogOpt = blogService.getBlogById(7L);

        // Verify results
        assertTrue(foundBlogOpt.isPresent());  // ensure blog is returned
        BlogInfo foundBlog = foundBlogOpt.get();
        assertEquals("kavys", foundBlog.getName());
        assertEquals("Spring Boot AOP", foundBlog.getTopic());
        assertEquals("Testing GET by ID", foundBlog.getContent());
    }
}
