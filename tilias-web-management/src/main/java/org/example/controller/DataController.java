package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.Data;
import org.example.pojo.Result;
import org.example.service.impl.DataServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
public class DataController {
    @Autowired
    private DataServiceImpl dataServiceImpl;

    @GetMapping("/report/empJobData")
    public Result jobOffer(){
        Data data=dataServiceImpl.jobOffer();
        return Result.success(data);

    }
    @GetMapping("/report/empGenderData")
    public Result genderList(){
        List<Map<String ,Integer>> list =dataServiceImpl.genderList();
        return Result.success(list);
    }



}
