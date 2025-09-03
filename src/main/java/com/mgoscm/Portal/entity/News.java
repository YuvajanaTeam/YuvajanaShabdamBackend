package com.mgoscm.Portal.entity;

import com.mgoscm.Portal.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class News {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String title;
    private String content;
    @Lob
    private byte[] image;
    private String category;
    private String author;
    private Status status;
    private Long publishedDate;
    @ManyToOne
    @JoinColumn(name = "pageId", nullable = false)
    private Page page;
}
