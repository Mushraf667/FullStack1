package com.example.Stack.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Stack.Model.StudentEntity;

public interface  StudentRepository  extends JpaRepository<StudentEntity, Integer> {
    
}
