package com.spring.springboot.services.interfaces;

import com.spring.springboot.dto.requests.CallRequestDTO;
import com.spring.springboot.dto.updates.CallStatusUpdateDTO;
import com.spring.springboot.models.Call;

public interface CallService {

    Call createCall(CallRequestDTO request);
    Call updateCallStatus(Long callId, CallStatusUpdateDTO updateDTO);
    Call findOne(Long id);
    void delete(Long callId);

}
