package com.spring.springboot.mappers.impl;

import com.spring.springboot.dto.TranslatorProfileRequestDTO;
import com.spring.springboot.dto.UserRequestDTO;
import com.spring.springboot.mappers.Mapper;
import com.spring.springboot.models.TranslatorProfile;
import com.spring.springboot.models.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TranslatorProfileRequestImpl implements Mapper<TranslatorProfile, TranslatorProfileRequestDTO> {

    ModelMapper modelMapper;

    public TranslatorProfileRequestImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public TranslatorProfileRequestDTO mapToDTO(TranslatorProfile translatorProfile) {
        return modelMapper.map(translatorProfile, TranslatorProfileRequestDTO.class);
    }

    @Override
    public TranslatorProfile mapToEntity(TranslatorProfileRequestDTO translatorProfile) {
        return modelMapper.map(translatorProfile, TranslatorProfile.class);
    }

}
