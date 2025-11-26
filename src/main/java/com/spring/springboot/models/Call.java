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
@Table(name = "calls")
public class Call extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer duration;
    private Boolean status;
    @Column(precision = 10, scale = 2)
    private BigDecimal sum;
    @Column(name = "translator_has_rated")
    private Boolean translatorHasRated;
    @Column(name = "user_has_rated")
    private Boolean userHasRated;
    @Column(name = "channel_name")
    private String channelName;
    @Column(name = "call_status")
    private Integer callStatus;
    @Column(name = "is_end_call")
    private Boolean isEndCall;

    @ManyToOne
    @JoinColumn(name = "caller_id")
    private User caller;

    @ManyToOne
    @JoinColumn(name = "recipient_id")
    private User recipient;

    @ManyToOne
    @JoinColumn(name = "file_id")
    private File file;
}
