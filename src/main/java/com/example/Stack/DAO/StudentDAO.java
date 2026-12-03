package com.example.Stack.DAO;

import java.util.List;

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
    public List<StudentEntity> getAllStudent(){
        return repository.findAll();
    }
    public StudentEntity getStudentById(int id){
        return repository.findById(id).get();
    }
    public void deleteStudent(int id){
        repository.deleteById(id);
    }
    public StudentEntity updateStudent(int id,StudentEntity student){

        StudentEntity oldData=repository.findById(id).orElseThrow();

        oldData.setName(student.getName());
        oldData.setDepartment(student.getDepartment());
        oldData.setAge(student.getAge());

        return repository.save(oldData);

    }
}
