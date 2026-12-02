package com.example.Student.Service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.example.Student.DAO.StudentDAO;
import com.example.Student.Model.StudentEntity;


@Service 
public class StudentService {
    
    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public StudentEntity StudId(StudentEntity student){
        return dao.StuID(student);
    }

    public List<StudentEntity> StuALL(){
        return dao.studall();
    }

    public StudentEntity StubyID(int id){
        return dao.getstuID(id);
    }

    public void deleteID(int id){
        dao.DeletebyId(id);
    }

    public StudentEntity UpdateStu(int id,StudentEntity stu){
        return dao.upstu(id, stu);
    }

}
