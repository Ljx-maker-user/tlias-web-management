package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.Emp;
import org.example.pojo.PageResult;
import org.example.pojo.ParamQuery;
import org.example.pojo.Result;
import org.example.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/emps")
@Slf4j
@RestController
public class
EmpController {
    @Autowired
    private EmpService empService;
    @GetMapping
    public Result findemp(ParamQuery paramQuery){
        PageResult<Emp> pg= empService.findemp(paramQuery);
        return Result.success(pg);
    }
    @PostMapping
    public Result save(@RequestBody Emp emp){
        empService.save(emp);
        return Result.success();
    }
    @DeleteMapping
    public Result deleteById(@RequestParam List<Integer> ids){

        empService.deleteById(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result reflect(@PathVariable Integer id){
        Emp emp = empService.reflect(id);

        return Result.success(emp);
    }
    @PutMapping
    public Result update(@RequestBody Emp emp){
        empService.update(emp);
        return Result.success();
    }









}
