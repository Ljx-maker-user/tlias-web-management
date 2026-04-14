package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface DataMapper {

    @Select("select  (case job when 1 then '班主任'when 2 then '讲师' when 3 then '学工主管'when 4 then '教研主管' when 5 then '咨询师'end) m,count(*) e from emp group by job order by e;\n")
    List<Map<String,Object>> jobOffer();

    @Select("select (case gender when 1 then '男性员工' when 2 then '女性员工' end ) name,count(*) value from emp group by gender order by value desc;\n")
    List<Map<String ,Integer>>  genderList();












}
