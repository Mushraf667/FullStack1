package com.example.Stack.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Stack.Model.StudentEntity;
import com.example.Stack.Service.StudentService;

@CrossOrigin (origins="*")
@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String name() {
        return "Hello world";
    }

    @PostMapping("/add")
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    @GetMapping("/getstud")
    public List<StudentEntity> getStud() {
        return service.getAllStud();
    }

    @GetMapping("/getid/{id}")
    public StudentEntity getbyid(@PathVariable int id) {
        return service.getStudByid(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteStud(@PathVariable  int id){
        try{
            service.deleteStudbyid(id);
            return "Deleted Successfully";
        }
        catch(Exception e)
        {
            return "Error";
        }
    }
    @PutMapping("/update/{id}")
    public StudentEntity updtStudent(@PathVariable int id,@RequestBody StudentEntity student){
        return service.updateStud(id, student);
    }

}