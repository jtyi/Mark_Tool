package com.baidu.demo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Test02 {
    public static void main(String[] args) {
        //获取当天时间
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 获取当天的0点01分
        LocalDateTime startOfDay = today.atStartOfDay().plusMinutes(1);
        String startformat = startOfDay.format(formatter);

        // 获取当天的23:59分
        LocalDateTime endOfDay = LocalDateTime.of(today, LocalTime.MAX);
        String endformat = endOfDay.format(formatter);

        System.out.println("当天的0点01分：" + startOfDay);
        System.out.println("当天的23:59分：" + endOfDay);
        System.out.println(startformat);
        System.out.println(endformat);
    }
}
