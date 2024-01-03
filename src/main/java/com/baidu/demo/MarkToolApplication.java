package com.baidu.demo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
@Slf4j//使用log.info日志输出在控制台
@SpringBootApplication
@MapperScan("com.baidu.demo.Mapper") //mapper接口扫描配置
public class MarkToolApplication {
    public static void main(String[] args) {
        SpringApplication.run(MarkToolApplication.class, args);
        log.info("项目启动");
    }
}
