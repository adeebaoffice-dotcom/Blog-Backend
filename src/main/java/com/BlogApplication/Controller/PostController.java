
package com.BlogApplication.Controller;

import com.BlogApplication.model.post;
import com.BlogApplication.Service.PostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*")
public class PostController {

    @Autowired
    private PostService service;

    // Get all posts
    @GetMapping
    public List<post> getAll() {
        return service.getAll();
    }

    // Get post by ID
    @GetMapping("/{id}")
    public post getOne(@PathVariable Long id) {
        return service.getOne(id);
    }

    // Create post
    @PostMapping
    public post create(@RequestBody post p) {
        return service.create(p);
    }

    // Update post
    @PutMapping("/{id}")
    public post update(@PathVariable Long id,
                       @RequestBody post p) {
        return service.update(id, p);
    }

    // Delete post
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Post deleted successfully";
    }
}
