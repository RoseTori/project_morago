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
@Table(name = "deposits")
public class Deposit extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_hodler")
    private String accountHodler;
    @Column(name = "name of bank")
    private String nameOfBank;
    @Column(precision = 10, scale = 2)
    private BigDecimal won;
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
