package com.baidu.demo.controller;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baidu.demo.common.Result;
import com.baidu.demo.entity.DetailTable;
import com.baidu.demo.request.DetailTableReq;
import com.baidu.demo.service.StartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.Date;


@Slf4j
@RestController
@RequestMapping("/Operate")//用来存数据到detailTable表
public class StartController {
    @Autowired
    private StartService startService;


    ///根据用户id以及各种采集场景，查询username，并存入表中
    @PostMapping ("start")
    public Result<DetailTable> InsertDetailTable(@RequestBody DetailTable detailTable){


        //String dateTimeStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        DetailTable detailTable1 = startService.InsertDetail(detailTable);//插入数据
        //DetailTable message = startService.getMessage(detailTable1);
        return Result.success(detailTable1);
    }



    @PostMapping ("end")//点击结束，传入userid，计算结束时间，同时把结束时间以及时间间隔数据存入表格
    public Result<Date> endtime( @RequestBody DetailTableReq req) throws ParseException {
//        //获取总间隔时间（秒）
        DetailTable beginTime = startService.getBeginTime(req);//根据userid以及begintime获取开始时间，并算出时间间隔
        long startTime = beginTime.getBeginTime().getTime();
        DateTime endTime1 = DateUtil.date();

        //时间戳
        long diff=startTime - endTime1.getTime();
//        long diffSeconds = diff / 1000;//秒
//        long diffMinutes = diff / (60 * 1000);//分
//        long diffHours = diff / (60 * 60 * 1000);//小时



        long second = diff / 1000;
        long seconds = second % 60;
        long minutes = second / 60;
        long hours = 0;
        if (minutes >= 60) {
            hours = minutes / 60;
            minutes = minutes % 60;
        }
        String timeString = "";
        String secondString = "";
        String minuteString = "";
        String hourString = "";
        if (seconds < 10) {
            secondString = "0" + seconds + "秒";
        } else {
            secondString = seconds + "秒";
        }
        if (minutes < 10 && hours < 1) {
            minuteString = minutes + "分";
        } else if (minutes < 10) {
            minuteString = "0" + minutes + "分";
        } else {
            minuteString = minutes + "分";
        }
        if (hours != 0) {
            timeString = hourString + minuteString + secondString + "共"+diff+"毫秒";
        } else {
            timeString = minuteString + secondString +","+ "共"+diff+"毫秒";
        }


        DetailTable detailTable1 = new DetailTable();
        //前端传来的两个参数，Id和userId，根据其进行查找数据并插入
        detailTable1.setId(req.getId());
        detailTable1.setUserId(req.getUserId());

        detailTable1.setBeginTime(beginTime.getBeginTime());
        detailTable1.setEndTime(endTime1);
        detailTable1.setRecoadTime(timeString);
        startService.setEndAndREcoadTime(detailTable1);//把结束时间以及时间间隔存入
        //插入后把用户信息继续保存在session中
        return Result.success(endTime1);
    }
}
