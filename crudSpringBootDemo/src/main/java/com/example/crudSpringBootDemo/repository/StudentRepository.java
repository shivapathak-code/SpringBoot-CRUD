package com.example.crudSpringBootDemo.repository;

import com.example.crudSpringBootDemo.dto.StudentReqDTO;
import com.example.crudSpringBootDemo.entity.Student;

import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public interface StudentRepository extends JpaRepository<Student , Long> {

    Optional<Student> findByIdAndDeletedIsFalse(Long aLong);
    List<Student>  findByDeletedIsFalse();


}
