package com.spring.springboot.mappers;

public interface Mapper<A,B> {

    B mapToDTO(A a);


    A mapToEntity(B b);
}
