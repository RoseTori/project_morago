package com.spring.springboot.models;

import com.fasterxml.jackson.databind.ser.Serializers;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class SignalingMessage {

    private String type;
    private Long callId;
    private Object payload;
    private String senderId;
    private String recipientId;
}
