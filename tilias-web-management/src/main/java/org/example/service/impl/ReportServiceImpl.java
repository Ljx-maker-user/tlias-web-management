package org.example.service.impl;

import org.example.mapper.ReportMapper;
import org.example.pojo.ClazzCount;
import org.example.pojo.Report;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl {

    @Autowired
    private ReportMapper reportMapper;

    public List<Report> getStudentDegreeeDate() {
        List<Report> listreport = reportMapper.getStudentDegreeeDate();
        return listreport;
    }

    public ClazzCount getStudentCountData() {
        List<Map<String, Object>> countList = reportMapper.getStudentCountData();
        if (!CollectionUtils.isEmpty(countList)) {
            List<Object> clazzList = countList.stream().map(map -> {
                return map.get("cname");
            }).toList();

            List<Object> dataList = countList.stream().map(map -> {
                return map.get("scount");
            }).toList();

            return new ClazzCount(clazzList, dataList);
        }
        return null;
    }
}