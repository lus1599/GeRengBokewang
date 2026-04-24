package com.lishusheng.blog.service;

import com.lishusheng.blog.dto.PostRequest;
import com.lishusheng.blog.model.Category;
import com.lishusheng.blog.model.Post;
import com.lishusheng.blog.model.Tag;
import com.lishusheng.blog.model.User;
import com.lishusheng.blog.repository.PostRepository;
import com.lishusheng.blog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public Page<Post> getPublishedPosts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return postRepository.findByStatus("PUBLISHED", pageable);
    }

    @Transactional(readOnly = true)
    public Page<Post> getPublishedPostsByCategory(String categorySlug, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return postRepository.findByStatusAndCategorySlug("PUBLISHED", categorySlug, pageable);
    }

    @Transactional(readOnly = true)
    public Post getPostBySlug(String slug) {
        return postRepository.findBySlugWithDetails(slug)
                .orElseThrow(() -> new RuntimeException("文章不存在"));
    }

    @Transactional(readOnly = true)
    public Page<Post> searchPosts(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return postRepository.searchPublishedPosts(keyword, pageable);
    }

    // Admin methods
    @Transactional(readOnly = true)
    public Page<Post> getAllPosts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return postRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Post getPostById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("文章不存在"));
    }

    @Transactional
    public Post createPost(PostRequest request, String username) {
        Post post = new Post();
        return updatePostFields(post, request, username);
    }

    @Transactional
    public Post updatePost(Long id, PostRequest request, String username) {
        Post post = getPostById(id);
        return updatePostFields(post, request, username);
    }

    private Post updatePostFields(Post post, PostRequest request, String username) {
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setSummary(request.getSummary());
        post.setCoverImage(request.getCoverImage());
        post.setStatus(request.getStatus() != null ? request.getStatus() : "DRAFT");

        if (request.getSlug() != null && !request.getSlug().isBlank()) {
            post.setSlug(request.getSlug());
        } else {
            post.setSlug(request.getTitle().toLowerCase()
                    .replaceAll("[^a-z0-9\\u4e00-\\u9fa5]+", "-")
                    .replaceAll("^-|-$", ""));
        }

        if (request.getCategoryId() != null) {
            Category category = categoryService.findById(request.getCategoryId());
            post.setCategory(category);
        }

        if (request.getTagIds() != null && !request.getTagIds().isEmpty()) {
            Set<Tag> tags = request.getTagIds().stream()
                    .map(tagService::findById)
                    .collect(Collectors.toSet());
            post.setTags(tags);
        } else {
            post.setTags(new HashSet<>());
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        post.setUser(user);

        return postRepository.save(post);
    }

    @Transactional
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long getPublishedCount() {
        return postRepository.countByStatus("PUBLISHED");
    }

    @Transactional(readOnly = true)
    public long getDraftCount() {
        return postRepository.countByStatus("DRAFT");
    }
}
