package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.*;
import org.example.service.impl.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/students")
@RestController
@Controller
@Slf4j
public class StudentController {
    @Autowired
    private StudentServiceImpl studentServiceImpl;

    @GetMapping
    public Result selectStudent(StudentBegin studentBegin) {
        StudentResult sr=studentServiceImpl.selectStudent(studentBegin);
        return Result.success(sr);
    }


    @DeleteMapping("/{ids}")
    public Result deleteStudent(@PathVariable String ids) {
        studentServiceImpl.deleteStudent(ids);
        return Result.success();
    }

    @PostMapping
    public Result addStudent(@RequestBody Student  student) {
        studentServiceImpl.addStudent(student);
        return Result.success();




    }

    @GetMapping("/{id}")

    public Result selectStudentById(@PathVariable String id) {
        Student student= studentServiceImpl.selectStudentById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result updateStudent(@RequestBody Student student) {
        studentServiceImpl.updateStudent(student);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result updateStudentViolation(@PathVariable  String id, @PathVariable String score ) {
        Violation violation=new Violation();
        violation.setId(id);
        violation.setScore(score);


        studentServiceImpl.updateStudentViolation(violation);
        return Result.success();
    }





}
