package org.example.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.example.pojo.Emp;
import org.example.pojo.LoginInfo;
import org.example.pojo.ParamQuery;

import java.util.List;
@Mapper
public interface EmpMapper {
//    @Select("select count(*) from emp e left join dept d on e.dept_id=d.id")
//    public Long count();
//    @Select("select e.*,d.name deptName from emp e left join  dept d on e.dept_id=d.id order by e.update_time desc limit #{start},#{pageSize}")
//    public List<Emp> list(Integer start, Integer pageSize);
//    进阶版
//      @Select("select e.*,d.name deptName from emp e left join  dept d on e.dept_id=d.id order by e.update_time desc ")
//
//



      public List<Emp> list(ParamQuery paramQuery);


      @Options(useGeneratedKeys = true, keyProperty = "id")
      @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
              "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
      public void insertEmp(Emp emp);



      public void deleteByIds(List<Integer> ids);


      Emp reflect(Integer id);


      void update(Emp emp);


      @Select("select id,username,name  from emp where username=#{username} and password=#{password}")
      LoginInfo login(Emp emp);



}
