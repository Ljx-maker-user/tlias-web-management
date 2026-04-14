package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.Dept;
import org.example.pojo.Result;
import org.example.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//记录日志注解
@Slf4j
@RequestMapping("/depts")
@RestController
@CrossOrigin(origins = "*") // 允许前端跨域访问，测试专用
public class DeptController {

//    private static final Logger logger = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;

    @RequestMapping
    public Result list(){

        List<Dept> listDept=deptService.findAll();
        return Result.success(listDept);
    }

    @DeleteMapping
    public Result deleteById(Integer id){
//        {}为占位符便于拼接字符串
        log.info("记录id:{}",id);
        deptService.deleteById(id);
        return Result.success();
    }
    @PostMapping
    public Result add(@RequestBody Dept dept){
        deptService.add(dept);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        Dept dept=deptService.findById(id);
        return Result.success(dept);
    }
    @PutMapping
    public Result update(@RequestBody Dept dept){
        deptService.update(dept);
        return Result.success();
    }
}