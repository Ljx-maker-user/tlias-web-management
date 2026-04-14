package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.ClazzCount;
import org.example.pojo.Report;
import org.example.pojo.Result;
import org.example.service.impl.ReportServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/report")
class ReportController {
    @Autowired
    ReportServiceImpl reportServiceImpl;

    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeeDate(){
        List<Report> listreport= reportServiceImpl.getStudentDegreeeDate();
        return Result.success(listreport);
    }
    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        ClazzCount clazzCount= reportServiceImpl.getStudentCountData();
        return Result.success(clazzCount);


    }




}
