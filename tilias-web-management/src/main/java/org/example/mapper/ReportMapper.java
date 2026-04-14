package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.example.pojo.Report;

import java.util.List;
import java.util.Map;

@Mapper
public interface ReportMapper {

    @Select("SELECT \n" +
            "    CASE degree " +
            "        WHEN 1 THEN '初中' " +
            "        WHEN 2 THEN '高中'\n" +
            "        WHEN 3 THEN '大专'\n" +
            "        WHEN 4 THEN '本科'\n" +
            "        WHEN 5 THEN '硕士'\n" +
            "        WHEN 6 THEN '博士'\n" +
            "    END AS name,\n" +
            "    COUNT(*) AS value\n" +
            "FROM student \n" +
            "GROUP BY degree\n" +
            "ORDER BY degree")
    public List<Report> getStudentDegreeeDate();




    @Select("select c.name cname , count(s.id) scount from clazz c  left join student s on s.clazz_id = c.id group by c.name order by count(s.id) desc ")
    List<Map<String,Object>> getStudentCountData();

}
