package com.spring.springboot.mappers;

import com.spring.springboot.dto.UserResponeDTO;
import com.spring.springboot.models.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UserMapperImpl implements Mapper<User, UserResponeDTO> {

    private ModelMapper modelMapper;

    public UserMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserResponeDTO mapToDTO(User user) {
        return modelMapper.map(user, UserResponeDTO.class);
    }

    @Override
    public User mapToEntity(UserResponeDTO user) {
        return modelMapper.map(user, User.class);
    }
}
