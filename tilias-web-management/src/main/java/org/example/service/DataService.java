package org.example.service;

import org.example.pojo.Data;

import java.util.List;
import java.util.Map;

public interface DataService {
    Data jobOffer();
    List<Map<String ,Integer>> genderList();

}
