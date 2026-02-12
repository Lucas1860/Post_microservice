package com.cmsblog.Post_microservice.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document("posts")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Post {

    @Id
    private String id;

    private String title;
    private String content;

    private String authorId;
    private String authorUsername;

    private LocalDateTime createdAt;
}
