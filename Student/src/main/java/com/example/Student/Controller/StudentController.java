package com.example.Student.Controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.example.Student.Model.StudentEntity;
import com.example.Student.Service.StudentService;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;




@RestController 
@RequestMapping("/api")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service){
        this.service = service;
    }


    @PostMapping("/students")
    public StudentEntity getAllStudents(@RequestBody StudentEntity Details){
        return service.StudId(Details);
    }

    @GetMapping("/students")
    public List<StudentEntity> AllStudents(){
        return service.StuALL();
    }

    @PutMapping("/students/{id}")
    public StudentEntity putMethodName(@PathVariable int id,@RequestBody StudentEntity student) {
        return service.UpdateStu(id,student);
    
    }

    @GetMapping("/students/{id}")
    public StudentEntity StudentDetails(@PathVariable int id) {
        return service.StubyID(id);
    }
    
    @DeleteMapping("/students/{id}")
    public String DeleteById(@PathVariable int id){
        service.deleteID(id);
        return "deleted Successfuly "+id;
    }
    
}
