package org.example.service.impl;

import org.example.mapper.DataMapper;
import org.example.pojo.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DataServiceImpl {

    @Autowired
    private DataMapper dataMapper;

    public Data jobOffer( ) {
        List<Map<String,Object>>  listMapper= dataMapper.jobOffer();
        List<Object> jobList = listMapper.stream().map(dataMap -> dataMap.get("m")).toList();
        List<Object> dataList = listMapper.stream().map(dataMap -> dataMap.get("e")).toList();

        return new Data(jobList, dataList);
    }

    public List<Map<String ,Integer>>  genderList( ) {
        List<Map<String ,Integer>> list=dataMapper.genderList();
        return list;
    }










}

