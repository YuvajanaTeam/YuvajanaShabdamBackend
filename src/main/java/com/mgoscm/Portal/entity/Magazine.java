package com.mgoscm.Portal.entity;

import com.mgoscm.Portal.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Magazine {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String title;
    private String issueNumber;
    private Long publishedDate;
    @Lob
    private byte[] coverImage;
    private Status status;
    private Long createdAt;
    private Long updatedAt;
}
