package com.Blog1.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Blog1.Repository.BlogRepository;
import com.Blog1.model.BlogInfo;

@Service
public class BlogService {
    @Autowired
    private BlogRepository blogRepository;
    
    // Get all blogs
    public List<BlogInfo> getAllBlogs() {
        return blogRepository.findAll();
    }

    // Get blog by ID
    public Optional<BlogInfo> getBlogById(Long id) {
        return blogRepository.findById(id);
    }

    // Add blog
    public BlogInfo addBlog(BlogInfo blog) {
        return blogRepository.save(blog);
    }

    // Delete blog by ID
    public void deleteBlog(Long id) {
        blogRepository.deleteById(id);
    }

    // Update blog
    public BlogInfo updateBlog(Long id, BlogInfo blog) {
        return blogRepository.findById(id)
                .map(existingBlog -> {
                    existingBlog.setName(blog.getName());
                    existingBlog.setTopic(blog.getTopic());
                    existingBlog.setContent(blog.getContent());
                    existingBlog.setDate(blog.getDate());
                    return blogRepository.save(existingBlog);
                })
                .orElse(null); // Or throw exception
    }
}
