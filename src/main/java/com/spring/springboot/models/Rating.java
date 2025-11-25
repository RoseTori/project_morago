package com.spring.springboot.models;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Component;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "ratings")
public class Rating extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(precision = 15, scale = 2)
    private Double grade;

    @ManyToOne
    @JoinColumn(name = "who_user_id")
    private User rater;

    @ManyToOne
    @JoinColumn(name = "to_whom_user_id")
    private User rated;
}
