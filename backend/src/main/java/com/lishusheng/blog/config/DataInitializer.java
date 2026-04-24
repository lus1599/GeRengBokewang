package com.lishusheng.blog.config;

import com.lishusheng.blog.model.Category;
import com.lishusheng.blog.model.Post;
import com.lishusheng.blog.model.User;
import com.lishusheng.blog.repository.CategoryRepository;
import com.lishusheng.blog.repository.PostRepository;
import com.lishusheng.blog.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PostRepository postRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        // Create admin user
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setNickname("李陆生");
        admin.setRole("ADMIN");
        userRepository.save(admin);

        // Create categories
        Category tech = new Category();
        tech.setName("技术");
        tech.setSlug("tech");
        tech.setDescription("技术相关文章");
        categoryRepository.save(tech);

        Category life = new Category();
        life.setName("生活");
        life.setSlug("life");
        life.setDescription("生活随笔");
        categoryRepository.save(life);

        Category notes = new Category();
        notes.setName("随笔");
        notes.setSlug("notes");
        notes.setDescription("日常感想");
        categoryRepository.save(notes);

        // Create sample posts
        Post post1 = new Post();
        post1.setTitle("欢迎来到李陆生的博客");
        post1.setSlug("welcome");
        post1.setContent("# 欢迎来到我的博客\n\n这是我的第一篇博客文章。\n\n## 关于我\n\n一名热爱技术的开发者。\n\n## 关于这个博客\n\n这里将分享技术文章、生活感悟和各种有趣的内容。\n\n```java\npublic class Hello {\n    public static void main(String[] args) {\n        System.out.println(\"Hello, World!\");\n    }\n}\n```\n\n感谢你的访问！");
        post1.setSummary("这是我的第一篇博客文章，欢迎大家的访问。");
        post1.setStatus("PUBLISHED");
        post1.setCategory(tech);
        post1.setUser(admin);
        postRepository.save(post1);

        Post post2 = new Post();
        post2.setTitle("Spring Boot 入门指南");
        post2.setSlug("spring-boot-intro");
        post2.setContent("# Spring Boot 入门指南\n\nSpring Boot 是目前 Java 领域最流行的微服务框架。\n\n## 为什么选择 Spring Boot\n\n- 简化配置\n- 内嵌服务器\n- 自动配置\n- 生态丰富\n\n## 快速开始\n\n```xml\n<parent>\n    <groupId>org.springframework.boot</groupId>\n    <artifactId>spring-boot-starter-parent</artifactId>\n    <version>3.2.0</version>\n</parent>\n```\n\n更多内容敬请期待。");
        post2.setSummary("Spring Boot 入门指南，帮助你快速上手 Java 微服务开发。");
        post2.setStatus("PUBLISHED");
        post2.setCategory(tech);
        post2.setUser(admin);
        postRepository.save(post2);

        Post post3 = new Post();
        post3.setTitle("记录一次美好的旅行");
        post3.setSlug("beautiful-trip");
        post3.setContent("# 记录一次美好的旅行\n\n生活不止眼前的代码，还有远方的风景。\n\n## 旅途见闻\n\n旅行的意义不在于目的地，而在于沿途的风景和看风景的心情。\n\n> 要么读书，要么旅行，身体和灵魂总有一个在路上。\n\n期待下一次出发。");
        post3.setSummary("生活不止眼前的代码，还有远方的风景。记录一次难忘的旅行经历。");
        post3.setStatus("PUBLISHED");
        post3.setCategory(life);
        post3.setUser(admin);
        postRepository.save(post3);
    }
}
