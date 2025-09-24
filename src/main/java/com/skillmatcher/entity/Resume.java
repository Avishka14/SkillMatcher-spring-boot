package com.skillmatcher.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "resumes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String filePath;

    @Lob
    private String parsedText;

    @Lob
    private String summary;

    @Column(columnDefinition = "json")
    private String skills;

    @Column(columnDefinition = "json")
    private String embedding;

    private LocalDateTime uploadedAt = LocalDateTime.now();
}
