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
public class Advertisement {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private String title;
    private String description;
    @Lob
    private byte[] image;
    @AttributeOverrides({
            @AttributeOverride(name = "top", column = @Column(name = "image_top")),
            @AttributeOverride(name = "left", column = @Column(name = "image_left")),
            @AttributeOverride(name = "height", column = @Column(name = "image_height")),
            @AttributeOverride(name = "width", column = @Column(name = "image_width"))
    })
    private Coordinates imageCoordinates;
    private Long startDate;
    private Long endDate;
    private Status status;
    @ManyToOne
    @JoinColumn(name = "pageId", nullable = false)
    private Page page;
}
