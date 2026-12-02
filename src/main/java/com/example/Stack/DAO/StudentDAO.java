package com.example.Stack.DAO;

import org.springframework.stereotype.Component;

import com.example.Stack.Model.StudentEntity;
import com.example.Stack.Repository.StudentRepository;

@Component 
public class StudentDAO {
    
    private StudentRepository repository;

    public StudentDAO(StudentRepository repository){
        this.repository=repository;
    }
    public StudentEntity saveStudent(StudentEntity student){
        return repository.save(student);
    }
}
