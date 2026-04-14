package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.pojo.Clazz;
import org.example.pojo.ClazzBegin;

import java.util.List;

@Mapper
public interface ClassRoomMapper {



    List<Clazz> selectClazzRoom(ClazzBegin clazzBegin);


    @Delete("delete from clazz where id=#{id}")
    void deleteClassRoom(Integer id);

    @Insert("INSERT INTO clazz (name, room, begin_date, end_date, master_id, subject, update_time, create_time) " +
            "VALUES (#{name}, #{room}, #{beginDate}, #{endDate}, #{masterId}, #{subject}, #{updateTime}, #{createTime})")
    void postClassroom(Clazz clazz);


    @Select("select * from clazz where id=#{id}")
    Clazz selectById(Integer id);




    void putClassroom(Clazz clazz);
    @Select("select * from clazz")
    List<Clazz> selectAllClassroom();






    }


