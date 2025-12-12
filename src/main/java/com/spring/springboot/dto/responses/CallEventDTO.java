package com.spring.springboot.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CallEventDTO {

    String role;
    Long callId;
    String status;
    String channelName;
    Integer duration;
}
