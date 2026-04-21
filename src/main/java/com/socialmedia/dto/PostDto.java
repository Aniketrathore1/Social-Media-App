package com.socialmedia.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostDto {
    private Long id;
    private String content;
    private String imageUrl;
    private String createdAt;
    private String updatedAt;
    private Long userId;
    private String username;
}
