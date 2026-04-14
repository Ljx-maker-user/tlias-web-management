package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.pojo.Student;
import org.example.pojo.StudentBegin;
import org.example.pojo.Violation;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<Student> selectStudent(StudentBegin studentBegin);

    @Delete("delete from student where id=#{id}")
    void deleteStudent(String id);


    @Insert("insert into student (name,no,gender,phone,id_card,is_college,address,degree,graduation_date,clazz_id) values(#{name},#{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree},#{graduationDate},#{clazzId})")
    void addStudent(Student student);

    @Select("select s.* from student s where id=#{id}")
    Student selectStudentById(String id);

    @Update("update student set name=#{name},no=#{no},gender=#{gender},phone=#{phone},degree=#{degree},id_card=#{idCard},is_college=#{isCollege},address=#{address},graduation_date=#{graduationDate},violation_count=#{violationCount},violation_score=#{violationScore},clazz_id=#{clazzId} where id=#{id}")

    void updateStudent(Student student);


    @Update("update student set violation_count=violation_count+1,violation_score=#{score}+violation_score where id=#{id}" )
    void updateStudentViolation(Violation violation);



}
