package com.example.Student.DAO;

import org.springframework.stereotype.Component;

import java.util.List;

import com.example.Student.Model.StudentEntity;
import com.example.Student.Repository.StudentRepository;

@Component 
public class StudentDAO {
    private final StudentRepository sturepo;

    public StudentDAO(StudentRepository sturepo){
        this.sturepo = sturepo;
    }
   
    public StudentEntity StuID(StudentEntity student){
        return sturepo.save(student);
    }

    public List<StudentEntity> studall(){
        return sturepo.findAll();
    }

    public StudentEntity getstuID(int id){
        return sturepo.findById(id).get();
    }

    public void DeletebyId(int id){
        sturepo.deleteById(id);
        
    }

    public StudentEntity upstu(int id, StudentEntity student){
        StudentEntity oldData = sturepo.findById(id).orElseThrow();

        oldData.setStudent_name(student.getStudent_name());
        oldData.setEmail(student.getEmail());
        oldData.setPhone_number(student.getPhone_number());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmission_date(student.getAdmission_date());
        oldData.setFee_status(student.getFee_status());

        return sturepo.save(oldData);
    }
}
