package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.mapper.StudentMapper;
import org.example.pojo.Student;
import org.example.pojo.StudentBegin;
import org.example.pojo.StudentResult;
import org.example.pojo.Violation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl {
    @Autowired
    private StudentMapper  studentMapper;




    public StudentResult<Student> selectStudent(StudentBegin studentBegin) {


        PageHelper.startPage(studentBegin.getPage(),studentBegin.getPageSize());
        List<Student> listStudent=studentMapper.selectStudent(studentBegin);
        Page<Student> p=(Page<Student>) listStudent;
        return new StudentResult<Student>(p.getTotal(),p.getResult());
    }
    public void deleteStudent(String ids){

        for(String id:ids.split(",")){
            studentMapper.deleteStudent(id);
        }

    }


    public void addStudent(Student student) {
        studentMapper.addStudent(student);
    }
    public Student selectStudentById(String id) {
        Student student= studentMapper.selectStudentById(id);
        return student;
    }

    public void updateStudent(Student student) {
        studentMapper.updateStudent(student);
    }

    public void updateStudentViolation(Violation violation) {

        studentMapper.updateStudentViolation(violation);
    }



}
