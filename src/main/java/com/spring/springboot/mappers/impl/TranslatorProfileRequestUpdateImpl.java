package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.requests.TranslatorProfileRequestUpdateDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.TranslatorProfile;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TranslatorProfileRequestUpdateImpl implements Mapper<TranslatorProfile, TranslatorProfileRequestUpdateDTO> {

    ModelMapper modelMapper;

    public TranslatorProfileRequestUpdateImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public TranslatorProfileRequestUpdateDTO mapToDTO(TranslatorProfile translatorProfile) {
        return modelMapper.map(translatorProfile, TranslatorProfileRequestUpdateDTO.class);
    }

    @Override
    public TranslatorProfile mapToEntity(TranslatorProfileRequestUpdateDTO translatorProfile) {
        return modelMapper.map(translatorProfile, TranslatorProfile.class);
    }
}
