package com.spring.springboot.models;


import jakarta.persistence.*;
import lombok.*;

import java.awt.*;
import java.math.BigInteger;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "users")
public class User extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String phone;
    private String password;
    @Column(name = "first_name", length = 200)
    private String firstName;
    @Column(name = "last_name", length = 200)
    private String lastName;
    private Double balance;
    private Double ratings;
    @Column(name = "total_ratings")
    private Integer totalRatings;
    @Column(name = "is_active")
    private Boolean isActive;
    @Column(name = "is_debtor")
    private Boolean isDebtor;


    @ManyToOne
    @JoinColumn(name = "image_id")
    private File image;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "translator_profile_id")
    private TranslatorProfile translatorProfile;

    @OneToOne
    @JoinColumn(name = "user_profile_id")
    private UserProfile userProfile;


}
