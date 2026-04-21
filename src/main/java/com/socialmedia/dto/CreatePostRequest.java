package com.socialmedia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreatePostRequest {

    @NotBlank(message = "Content is required")
    @Size(max = 500, message = "Post cannot exceed 500 characters")
    private String content;

    private String imageUrl;
}
