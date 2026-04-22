package com.yuban.mapper;

import com.yuban.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    //整个流程：
    //前端传递数据，包括要加emp数据和工作经历（empExpr数据）
    //到service接收，然后通过接收emp数据和empExpr数据，传递给Mapper做insert，一个用的注解一个用的xml，emp数据通过@Options把id传回来
    //然后到empExpr，用xml的foreach可以多次录入，返回一个List，然后给每个List的数据用emp.getId加上empId
    public void insertBatch(List<EmpExpr> exprList);

    public void deleteByEmpIds(List<Integer> empIds);
}
