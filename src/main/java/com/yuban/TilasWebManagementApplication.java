package com.yuban;

import com.yuban.utils.AliyunOSSProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@ServletComponentScan
@SpringBootApplication
//@ComponentScan(basePackages = {"com.yuban"})在没有上面呢个注解的情况下，这个注解可以自定义启动类扫描
//项目的范围，可以将自己的一些工具包先加配置后，通过@Component自动注入，不加默认扫描本包（com.yuban)
public class TilasWebManagementApplication {
//还有另一种方法，自动实现配置：

    public static void main(String[] args) {
        SpringApplication.run(TilasWebManagementApplication.class, args);
    }
//  @Bean
//  public 第三方类 第三方对象(新类 新对象) {  // 返回类型 = 第三方类，参数 = 要注入的依赖
//      return new 第三方类(新对象);  // 手动 new，并把 Spring 已有的 Bean 传进去
//  }
}
