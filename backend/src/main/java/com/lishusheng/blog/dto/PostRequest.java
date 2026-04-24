package com.lishusheng.blog.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.Set;

@Data
public class PostRequest {
    @NotBlank(message = "标题不能为空")
    private String title;

    private String slug;
    private String content;
    private String summary;
    private String coverImage;
    private String status = "DRAFT";
    private Long categoryId;
    private Set<Long> tagIds;
}
