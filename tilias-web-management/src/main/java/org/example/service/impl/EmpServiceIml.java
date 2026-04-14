package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.mapper.EmpExprMapper;
import org.example.mapper.EmpMapper;
import org.example.pojo.*;
import org.example.service.EmpService;
import org.example.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceIml implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Override
    public PageResult<Emp> findemp(ParamQuery paramQuery) {

//        Long total = empMapper.count();
//        int start = (page - 1) * pagesize;
//        List<Emp> rows=empMapper.list(start,pagesize);
//        return new PageResult<Emp> (total,rows);
//        进阶版
          PageHelper.startPage(paramQuery.getPage(),paramQuery.getPageSize());

          List<Emp> emplist =empMapper.list(paramQuery);


          Page<Emp> p=(Page<Emp>) emplist;
          return new PageResult<Emp>(p.getTotal(),p.getResult());
    }
    @Transactional(rollbackFor = Exception.class)
    public void save(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        // 添加日志
        empMapper.insertEmp(emp);
        // 修复：这里逻辑写反了，应该是如果不为空才插入
        List<EmpExpr> exprList = emp.getExprList();
        if (!CollectionUtils.isEmpty(exprList)) {  // 修改：如果不为空
            exprList.forEach(empExpr -> {  // 修正语法：去掉多余的括号
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.insertBach(exprList);  // 注意方法名是 insertBatch 不是 insertBach
        }
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteById(List<Integer> ids){
        empMapper.deleteByIds(ids);
        empExprMapper.deleteByEmpIds(ids);
    }
    @Override
    public Emp reflect(Integer id){
        Emp emp=empMapper.reflect(id);
        return emp;
    }
    @Transactional(rollbackFor = Exception.class)
    public void update(Emp emp){
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        empExprMapper.deleteById(emp.getId());
        List<EmpExpr> listEmpExpr =emp.getExprList();
        if(!CollectionUtils.isEmpty(emp.getExprList())){

            listEmpExpr.forEach(empExpr ->
                empExpr.setEmpId(emp.getId()));
                empExprMapper.insertBach(listEmpExpr);
            }
        }


    public LoginInfo login(Emp emp){
        LoginInfo loginInfo=empMapper.login(emp);

        if(loginInfo!=null){

            Map<String,Object> claims=new HashMap<>();
            claims.put("id",loginInfo.getId());
            claims.put("username",loginInfo.getUsername());
            String jwt=JwtUtils.generateToken(claims);

            return new LoginInfo(loginInfo.getId(),loginInfo.getUsername(),loginInfo.getName(),jwt);



        }
        return null;

        }




    }




