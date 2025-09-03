package com.mgoscm.Portal.entity;

import com.mgoscm.Portal.enums.Category;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContentData {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    private Long userId;
    private String userName;
    private String articleTitle;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "top", column = @Column(name = "title_top")),
            @AttributeOverride(name = "left", column = @Column(name = "title_left")),
            @AttributeOverride(name = "height", column = @Column(name = "title_height")),
            @AttributeOverride(name = "width", column = @Column(name = "title_width"))
    })
    private Coordinates titleCoordinates;
    @Lob
    private byte[] image;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "top", column = @Column(name = "content1_top")),
            @AttributeOverride(name = "left", column = @Column(name = "content1_left")),
            @AttributeOverride(name = "height", column = @Column(name = "content1_height")),
            @AttributeOverride(name = "width", column = @Column(name = "content1_width"))
    })
    private Coordinates content1Coordinates;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "top", column = @Column(name = "content2_top")),
            @AttributeOverride(name = "left", column = @Column(name = "content2_left")),
            @AttributeOverride(name = "height", column = @Column(name = "content2_height")),
            @AttributeOverride(name = "width", column = @Column(name = "content2_width"))
    })
    private Coordinates content2Coordinates;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "top", column = @Column(name = "content3_top")),
            @AttributeOverride(name = "left", column = @Column(name = "content3_left")),
            @AttributeOverride(name = "height", column = @Column(name = "content3_height")),
            @AttributeOverride(name = "width", column = @Column(name = "content3_width"))
    })
    private Coordinates content3Coordinates;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "top", column = @Column(name = "image_top")),
            @AttributeOverride(name = "left", column = @Column(name = "image_left")),
            @AttributeOverride(name = "height", column = @Column(name = "image_height")),
            @AttributeOverride(name = "width", column = @Column(name = "image_width"))
    })
    private Coordinates imageCoordinates;
    private Category category;
    private String shortDescription;
    private String subCategory;
    private String language;
    private Long publishedDate;
    @Lob
    private String content1;
    @Lob
    private String content2;
    @Lob
    private String content3;
    @ManyToOne
    @JoinColumn(name = "pageId", nullable = false)
    private Page page;
}
