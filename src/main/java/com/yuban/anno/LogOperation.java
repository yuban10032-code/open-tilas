package com.yuban.anno;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)//注解在哪里生效
@Retention(RetentionPolicy.RUNTIME)//注解什么时候生效
public @interface LogOperation {
}
