package com.example.Stack.Service;

import java.util.List;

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
    public List<StudentEntity> getAllStud(){
        return dao.getAllStudent();
    }
    public StudentEntity getStudByid(int id){
        return dao.getStudentById(id);
    }
    public void deleteStudbyid(int id){
        dao.deleteStudent(id);
    }
    public StudentEntity updateStud(int id,StudentEntity student){
        return dao.updateStudent(id, student);
}
}