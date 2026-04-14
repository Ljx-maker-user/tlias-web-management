package org.example.service;

import org.example.pojo.Emp;
import org.example.pojo.LoginInfo;
import org.example.pojo.PageResult;
import org.example.pojo.ParamQuery;

import java.util.List;


public interface EmpService {
    PageResult<Emp> findemp(ParamQuery paramQuery);


    void save(Emp emp);
    void deleteById(List<Integer> ids);
    Emp reflect(Integer id);
    void update(Emp emp);

    LoginInfo login(Emp emp);

}
