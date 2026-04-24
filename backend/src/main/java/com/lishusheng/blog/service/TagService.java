package com.lishusheng.blog.service;

import com.lishusheng.blog.model.Tag;
import com.lishusheng.blog.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagService {

    private final TagRepository tagRepository;

    public List<Tag> findAll() {
        return tagRepository.findAll();
    }

    public Tag findById(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("标签不存在"));
    }

    public Tag create(Tag tag) {
        if (tagRepository.existsByName(tag.getName())) {
            throw new RuntimeException("标签名称已存在");
        }
        if (tag.getSlug() == null || tag.getSlug().isBlank()) {
            tag.setSlug(tag.getName().toLowerCase().replaceAll("\\s+", "-"));
        }
        return tagRepository.save(tag);
    }

    public void delete(Long id) {
        tagRepository.deleteById(id);
    }
}
