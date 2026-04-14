package org.example.service;

import org.example.pojo.Report;

import java.util.List;
import java.util.Map;

public interface ReportService {

    List<Report> getStudentDegreeeDate();
    List<Map> getStudentCountData();
}
