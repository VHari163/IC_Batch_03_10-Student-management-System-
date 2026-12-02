package com.example.Student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Student.Model.StudentEntity;


public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {

    
    
}
