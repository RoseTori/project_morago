package com.spring.springboot.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "translator_profiles")
public class TranslatorProfile extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "date_of_birth", length = 50)
    private String dateOfBirth;
    @Column(name = "is_availabel")
    private Boolean isAvailabel;
    @Column(name = "is_online")
    private Boolean isOnline;
    @Column(name = "level_of_korean")
    private String levelOfKorean;
}
