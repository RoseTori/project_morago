package com.spring.springboot.dto.updates;

import com.spring.springboot.models.CallStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CallStatusUpdateDTO {

    private CallStatus status;

}
