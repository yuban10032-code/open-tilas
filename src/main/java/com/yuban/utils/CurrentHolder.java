package com.yuban.utils;

public class CurrentHolder {
    //创建一个线程的特殊变量，仅作用于这个线程
    private static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();
    public static void setCurrentId(Integer empId) {
        CURRENT_LOCAL.set(empId);
    }
    public static Integer getCurrentId(){
        return CURRENT_LOCAL.get();
    }
    public static void remove(){
        CURRENT_LOCAL.remove();
    }
}
