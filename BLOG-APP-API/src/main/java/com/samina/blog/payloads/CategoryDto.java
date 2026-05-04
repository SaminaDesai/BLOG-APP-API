package com.samina.blog.payloads;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class CategoryDto {

    private Integer categoryId;

    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 50, message = "Title must be 3-50 characters")
    private String categoryTitle;

    @NotBlank(message = "Description is required")
    @Size(min = 5, max = 200, message = "Description must be 5-200 characters")
    private String categoryDescription;
}