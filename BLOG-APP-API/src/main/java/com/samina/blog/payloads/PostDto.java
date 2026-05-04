package com.samina.blog.payloads;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
public class PostDto {

    private Integer postId;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Content is required")
    private String content;

    private String imgName;
    private Date addedDate;

    // Nested DTOs
    private CategoryDto category;
    private UserDto user;
}