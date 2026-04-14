package org.example.service;

import org.example.pojo.Student;
import org.example.pojo.StudentBegin;
import org.example.pojo.StudentResult;
import org.example.pojo.Violation;

public interface StudentService {
    void deleteStudent(String ids);

    void addStudent(Student student);
    Student selectStudentById(String id);


    void updateStudentViolation(Violation violation);
    void updateStudent(Student student);
    StudentResult selectStudent(StudentBegin studentBegin);
}





