package com.Blog1.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
 
import com.Blog1.Service.BlogService;
import com.Blog1.model.BlogInfo;           // ✅ Make sure this class exists
 
 
@RestController
@RequestMapping("/blogs")
public class BlogController {
 
    @Autowired
    private BlogService blogService;

    @GetMapping
    public List<BlogInfo> getBlogs() {
        return blogService.getAllBlogs();
    }

    @GetMapping("/{id}")
    public Optional<BlogInfo> getBlogById(@PathVariable Long id) {
        return blogService.getBlogById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogInfo addBlog(@RequestBody BlogInfo blog) {
        return blogService.addBlog(blog);
    }

    @PutMapping("/{id}")
    public ResponseEntity updateBlog(@PathVariable Long id, @RequestBody BlogInfo blog) {
       
        BlogInfo updatedBlog = blogService.updateBlog(id, blog);
        if (updatedBlog != null) {
            return ResponseEntity.ok(updatedBlog);
        } else {
            return ResponseEntity.notFound().build(); // Blog with ID not found
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBlog(@PathVariable Long id) {
        blogService.deleteBlog(id);
    }
    
    
}