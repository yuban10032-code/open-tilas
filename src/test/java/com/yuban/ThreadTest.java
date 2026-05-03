package com.yuban;

import org.junit.jupiter.api.Test;

public class ThreadTest {
    private static ThreadLocal<String> local = new ThreadLocal<>();
    @Test
    public void m(){
        local.set("aaaa");
        System.out.println(Thread.currentThread().getName()+":"+local.get());
        new Thread(new Runnable() {
            @Override
            public void run() {
                local.set("1221e");
                System.out.println(Thread.currentThread().getName()+":"+local.get());
            }
        }).start();
    }
}
