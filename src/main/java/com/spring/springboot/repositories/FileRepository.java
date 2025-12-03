package com.spring.springboot.repositories;

import com.spring.springboot.models.File;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepository extends JpaRepository<File, Long> {

}
