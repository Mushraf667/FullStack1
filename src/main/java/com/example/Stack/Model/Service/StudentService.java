package com.example.Stack.Model.Service;

import org.springframework.stereotype.Service;

import com.example.Stack.DAO.StudentDAO;
import com.example.Stack.Model.StudentEntity;


@Service 
public class StudentService {
    private final StudentDAO dao;
    public StudentService(StudentDAO dao){
        this.dao=dao;
    }
    public StudentEntity addStudent(StudentEntity student)
    {
        return dao.saveStudent(student);
    }
}
