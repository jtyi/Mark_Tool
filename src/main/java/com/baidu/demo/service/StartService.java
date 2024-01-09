package com.baidu.demo.service;

import com.baidu.demo.entity.DetailTable;
import com.baidu.demo.request.DetailTableReq;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpSession;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

public interface StartService extends IService<DetailTable> {

    //将用户信息及采集场景存入表中，同时返回已经插入的数据全部
    DetailTable InsertDetail( DetailTable detailTable);


    //把结束时间以及时间间隔存入表中
    void setEndAndREcoadTime(DetailTable detailTable);

    DetailTable getBeginTime(DetailTableReq req) throws ParseException;

    DetailTable getMessage(DetailTable detailTable);

    List<DetailTable> getDocument(Long userId);

    Integer deleteDocument(DetailTable detailTable);

    List<DetailTable> getSelectDocument(Long userId, Date beginTime,Date endTime);
}
