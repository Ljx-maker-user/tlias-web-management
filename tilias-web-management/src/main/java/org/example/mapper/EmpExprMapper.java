package org.example.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.example.pojo.EmpExpr;

import java.util.List;

@Mapper
public interface EmpExprMapper {


    public void insertBach(List<EmpExpr> exprList);

    void deleteByEmpIds(List<Integer> empIds);
    @Delete("delete from emp_expr where emp_expr.emp_id= #{id}")
    void deleteById(Integer id);

}



