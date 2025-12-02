package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.responses.TranslatorProfileResponseDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.TranslatorProfile;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TranslatorProfileResponseImpl implements Mapper<TranslatorProfile, TranslatorProfileResponseDTO> {

    ModelMapper modelMapper;

    public TranslatorProfileResponseImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public TranslatorProfileResponseDTO mapToDTO(TranslatorProfile translatorProfile) {
        return modelMapper.map(translatorProfile, TranslatorProfileResponseDTO.class);
    }

    @Override
    public TranslatorProfile mapToEntity(TranslatorProfileResponseDTO translatorProfile) {
        return modelMapper.map(translatorProfile, TranslatorProfile.class);
    }
}
