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
@Table(name = "withdrawals")
public class Withdrawal extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number")
    private String accountNumber;
    @Column(name = "account_holder")
    private String accountHolder;
    @Column(name = "name_of_bank")
    private String nameOfBank;
    @Column(precision = 10, scale = 2)
    private BigDecimal sum;
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
