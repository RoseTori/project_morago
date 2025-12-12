package com.spring.springboot.dto.responses;

import com.spring.springboot.models.CallStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CallResponseDTO {

    private Long id;
    private CallStatus callStatus;
    private Integer duration;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String channelName;
    private Long callerId;
    private Long recipientId;

}
