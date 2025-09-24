package com.skillmatcher.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employer_id")
    private Employer employer;

    private String title;

    @Lob
    private String description;

    @Lob
    private String requirements;

    private String location;

    private String salaryRange;

    @Column(columnDefinition = "json")
    private String embedding;

    private LocalDateTime createdAt = LocalDateTime.now();
}
