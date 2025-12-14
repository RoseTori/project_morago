package com.spring.springboot.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "deposits")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Deposit extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // FIXED spelling
    @Column(name = "account_holder")
    private String accountHolder;

    @Column(name = "name_of_bank")
    private String nameOfBank;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal won;

    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}