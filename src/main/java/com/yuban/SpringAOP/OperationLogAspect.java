package com.yuban.SpringAOP;

import com.yuban.mapper.OperateLogMapper;
import com.yuban.pojo.OperateLog;
import com.yuban.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Slf4j
@Component
public class OperationLogAspect {
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.yuban.anno.LogOperation)")
    public Object logOperation(ProceedingJoinPoint pjp) throws Throwable {
        long begin = System.currentTimeMillis();
        Object result = pjp.proceed();
        long end = System.currentTimeMillis();
        long costTime = end - begin;
        OperateLog operateLog = new OperateLog();
        //getTarget获得 *对象* 本身（this是获得代理对象），然后用Class获取类
        operateLog.setClassName(pjp.getTarget().getClass().getName());
        //getSignature获得方法签名，描述方法是什么样（方法名，参数类型，返回类型）
        operateLog.setMethodName(pjp.getSignature().getName());
        //Arrays.toString是让数组变成字符串，getArgs获得方法参数
        operateLog.setMethodParams(Arrays.toString(pjp.getArgs()));
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setReturnValue(result != null ? result.toString() : "void");
        operateLog.setCostTime(costTime);
        operateLog.setOperateEmpId(getEmpId());
        operateLogMapper.insert(operateLog);

        return result;
    }

    public Integer getEmpId(){
        return CurrentHolder.getCurrentId();
    }
}
