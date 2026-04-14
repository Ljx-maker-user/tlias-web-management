package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.mapper.ClassRoomMapper;
import org.example.pojo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClassRoomServiceImpl {
    @Autowired
    private ClassRoomMapper classRoomMapper;

    public ClazzResult<Clazz> selectClassroom(ClazzBegin clazzBegin) {

        PageHelper.startPage(clazzBegin.getPage(),clazzBegin.getPageSize());

        List<Clazz> clazzlist =classRoomMapper.selectClazzRoom(clazzBegin);


        Page<Clazz> p=(Page<Clazz>) clazzlist;
        return new ClazzResult<Clazz>(p.getTotal(),p.getResult());

    }

    public void deleteClassroom(Integer id) {
        classRoomMapper.deleteClassRoom(id);
    }



    public void postClassroom(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        classRoomMapper.postClassroom(clazz);
    }


    public Clazz selectById(Integer id) {
        Clazz clazz=classRoomMapper.selectById(id);
        return clazz;
    }


    public void putClassroom(Clazz clazz) {


        clazz.setUpdateTime(LocalDateTime.now());
        classRoomMapper.putClassroom(clazz);
    }

    public List<Clazz> selectAllClassroom() {
        List<Clazz> listClazz=classRoomMapper.selectAllClassroom();
        return listClazz;
    }








}
