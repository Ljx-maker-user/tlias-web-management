package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.*;
import org.example.service.impl.ClassRoomServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/clazzs")
@Slf4j
@RestController
public class ClassRoomController {
    @Autowired
    public ClassRoomServiceImpl classRoomServiceImpl;

    @GetMapping
    public Result selectClassRoom(ClazzBegin clazzBegin) {
        ClazzResult clazzResult = classRoomServiceImpl.selectClassroom(clazzBegin);

        // 转换为前端期望的格式
        Map<String, Object> result = new HashMap<>();
        result.put("total", clazzResult.getTotal());
        result.put("records", clazzResult.getRows());  // 前端可能期望 records
        result.put("list", clazzResult.getRows());     // 或者期望 list

        return Result.success(result);
    }

    @DeleteMapping("/{id}")
    public Result deleteClassroom(@PathVariable Integer id) {
        classRoomServiceImpl.deleteClassroom(id);
        return Result.success();
    }

    @PostMapping
    public Result postClassroom(@RequestBody Clazz clazz) {
        classRoomServiceImpl.postClassroom(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id) {
        Clazz clazz = classRoomServiceImpl.selectById(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result putClassroom(@RequestBody Clazz clazz) {
        classRoomServiceImpl.putClassroom(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result selectAllClassroom() {
        List<Clazz> listClazz = classRoomServiceImpl.selectAllClassroom();
        return Result.success(listClazz);
    }
}