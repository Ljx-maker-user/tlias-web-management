package org.example.service;

import org.example.pojo.Clazz;
import org.example.pojo.ClazzBegin;
import org.example.pojo.ClazzResult;

import java.util.List;

public interface ClassRoomService {


    ClazzResult<Clazz> selectClassroom(ClazzBegin clazzbegin);

    void deleteClassroom(Integer id);


    void postClassroom(Clazz clazz);
    Clazz selectById(Integer id);

    void putClassroom(Clazz clazz);



    List<Clazz> selectAllClassroom();


}
