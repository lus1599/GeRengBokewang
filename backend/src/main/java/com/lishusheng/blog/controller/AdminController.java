package com.lishusheng.blog.controller;

import com.lishusheng.blog.dto.PostRequest;
import com.lishusheng.blog.model.Category;
import com.lishusheng.blog.model.Post;
import com.lishusheng.blog.model.Tag;
import com.lishusheng.blog.service.CategoryService;
import com.lishusheng.blog.service.PostService;
import com.lishusheng.blog.service.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PostService postService;
    private final CategoryService categoryService;
    private final TagService tagService;

    // Dashboard
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> dashboard() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("publishedCount", postService.getPublishedCount());
        stats.put("draftCount", postService.getDraftCount());
        stats.put("categoryCount", categoryService.findAll().size());
        return ResponseEntity.ok(stats);
    }

    // Posts management
    @GetMapping("/posts")
    public ResponseEntity<Page<Post>> getPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(postService.getAllPosts(page, size));
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<Post> getPost(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @PostMapping("/posts")
    public ResponseEntity<Post> createPost(@Valid @RequestBody PostRequest request,
                                            Authentication authentication) {
        return ResponseEntity.ok(postService.createPost(request, authentication.getName()));
    }

    @PutMapping("/posts/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Long id,
                                            @Valid @RequestBody PostRequest request,
                                            Authentication authentication) {
        return ResponseEntity.ok(postService.updatePost(id, request, authentication.getName()));
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<String> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.ok("删除成功");
    }

    // Categories management
    @GetMapping("/categories")
    public ResponseEntity<java.util.List<Category>> getCategories() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@Valid @RequestBody Category category) {
        return ResponseEntity.ok(categoryService.create(category));
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id,
                                                    @RequestBody Category category) {
        return ResponseEntity.ok(categoryService.update(id, category));
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.ok("删除成功");
    }

    // Tags management
    @GetMapping("/tags")
    public ResponseEntity<java.util.List<Tag>> getTags() {
        return ResponseEntity.ok(tagService.findAll());
    }

    @PostMapping("/tags")
    public ResponseEntity<Tag> createTag(@Valid @RequestBody Tag tag) {
        return ResponseEntity.ok(tagService.create(tag));
    }

    @DeleteMapping("/tags/{id}")
    public ResponseEntity<String> deleteTag(@PathVariable Long id) {
        tagService.delete(id);
        return ResponseEntity.ok("删除成功");
    }
}
