package com.spring.springboot.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "themes")
public class Theme extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(name = "korean_title")
    private String koreanTitle;
    @Column(precision = 10, scale = 2)
    private BigDecimal price;
    @Column(name = "night_price", precision = 10, scale = 2)
    private BigDecimal nightPrice;
    private String description;
    @Column(name = "is_popular")
    private Boolean isPopular;

    @ManyToOne
    @JoinColumn(name = "icon_id")
    private File file;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
