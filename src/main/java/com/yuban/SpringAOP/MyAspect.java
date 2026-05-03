package com.yuban.SpringAOP;

import com.yuban.anno.LogOperation;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class MyAspect {
//    public可省略，com.**.service意思是com下所有级的包，只要有service就行
    @Pointcut("execution(public void com.yuban.service.impl.DeptServiceImpl.deleteById(java.lang.Integer))")
    public void pt(){}
// JoinPoint和ProceedJoinPoint都可以用来获取目标类的信息，后者用来Around的调用
    @Before("@annotation(com.yuban.anno.LogOperation)")//给所有加上这个自定义注解的方法进行切面
    public void before(JoinPoint JP){
        log.info("before");
        Object object = JP.getTarget();
    }
}
