package com.baidu.demo.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baidu.demo.Mapper.StartMapper;
import com.baidu.demo.Mapper.UserMapper;
import com.baidu.demo.entity.DetailTable;
import com.baidu.demo.entity.User;
import com.baidu.demo.request.DetailTableReq;
import com.baidu.demo.service.StartService;
import com.baidu.demo.util.Tools;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class StartServiceImp extends ServiceImpl<StartMapper, DetailTable> implements StartService {
    @Autowired
    private StartMapper startMapper;
    @Autowired
    private UserMapper userMapper;

    //前端返回userid，以及选择路段的场景，再去把userid，username，以及路段场景存储
    //同时计算开始时间
    @Override
    public DetailTable InsertDetail(DetailTable detailTable) {
        //存入开始时间
        DetailTable detailTable1 = new DetailTable();
//        String dateString = "2023-12-22T11:05:48.000+0800";
//        String pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
//
//        String pattern ="yyyy-MM-dd HH:mm:ss";
//        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
//        String format = dateFormat.format(date);

        detailTable1.setUserId(detailTable.getUserId());
        detailTable1.setUserName(detailTable.getUserName());
        detailTable1.setTypeName(detailTable.getTypeName());
        detailTable1.setRoadName(detailTable.getRoadName());
        detailTable1.setGatherName(detailTable.getGatherName());

        Date date = DateUtils.round(new Date(), Calendar.SECOND);
        detailTable1.setBeginTime(date);
        startMapper.insert(detailTable1);
        return detailTable1;
    }
    //点击结束，先获取数据id，查询begintime
    @Override
    public DetailTable getBeginTime(DetailTableReq detailTable){
        LambdaQueryWrapper<DetailTable> QueryWrapper = new LambdaQueryWrapper<>();
          QueryWrapper.eq(DetailTable::getUserId,detailTable.getUserId())
                  .eq(DetailTable::getId,detailTable.getId());
                //.eq(DetailTable::getBeginTime,detailTable.getBeginTime());
        DetailTable detailTable1 = startMapper.selectOne(QueryWrapper);
        return detailTable1;
    }


    //暂时不用
    @Override
    public DetailTable getMessage(DetailTable detailTable) {
        LambdaQueryWrapper<DetailTable> QueryWrapper = new LambdaQueryWrapper<>();
        QueryWrapper.eq(DetailTable::getUserId,detailTable.getUserId())
                .eq(DetailTable::getUserName,detailTable.getUserName())
                .eq(DetailTable::getTypeName,detailTable.getTypeName())
                .eq(DetailTable::getRoadName,detailTable.getRoadName())
                .eq(DetailTable::getGatherName,detailTable.getGatherName())
                .eq(DetailTable::getBeginTime,detailTable.getBeginTime());
        DetailTable detailTable1 = startMapper.selectOne(QueryWrapper);
        return detailTable1;
    }

    //根据数据的开始时间,来插入
    //设置结束时间以及时间间隔,
    @Override
    public void setEndAndREcoadTime(DetailTable detailTable) {
        LambdaQueryWrapper<DetailTable> QueryWrapper = new LambdaQueryWrapper<>();
        QueryWrapper.eq(DetailTable::getUserId,detailTable.getUserId())
                    //.eq(DetailTable::getBeginTime,detailTable.getBeginTime());
                .eq(DetailTable::getId,detailTable.getId());
        //获取数据，并设置结束时间以及时间间隔，再根据QueryWrapper去更新数据
        DetailTable detailTable1 = startMapper.selectOne(QueryWrapper);
        detailTable1.setEndTime(detailTable.getEndTime());
        detailTable1.setRecoadTime(detailTable.getRecoadTime());
        startMapper.update(detailTable1,QueryWrapper);
    }


    //根据id，查询需要导出的数据

    @Override
    public List<DetailTable> getDocument(Long userId) {
        //获取当天时间
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // 获取当天的0点01分
        LocalDateTime startOfDay = today.atStartOfDay().plusMinutes(1);
        String startformat = startOfDay.format(formatter);

        // 获取当天的23:59分
        LocalDateTime endOfDay = LocalDateTime.of(today, LocalTime.MAX);
        String endformat = endOfDay.format(formatter);


        //根据用户名获取数据
        LambdaQueryWrapper<DetailTable> QueryWrapper = new LambdaQueryWrapper<>();
        QueryWrapper.eq(DetailTable::getUserId,userId)
                .isNotNull(DetailTable::getEndTime)
                .ge(DetailTable::getBeginTime,startformat).le(DetailTable::getEndTime,endformat);
        List<DetailTable> detailtablelist = startMapper.selectList(QueryWrapper);
        return detailtablelist;
    }

    @Override
    //根据userId,begintime,endtime获取想要时间段的数据
    public List<DetailTable> getSelectDocument(DetailTable detailTable) {
        LambdaQueryWrapper<DetailTable> QueryWrapper = new LambdaQueryWrapper<>();
        QueryWrapper.eq(DetailTable::getUserId,detailTable.getUserId())
                .isNotNull(DetailTable::getEndTime)
                .ge(DetailTable::getBeginTime,detailTable.getBeginTime())//数据采集的开始时间大于等于给定的初始时间
                .le(DetailTable::getBeginTime,detailTable.getEndTime());//数据采集的开始时间小于等于给定的结束时间
        List<DetailTable> detailtablelist = startMapper.selectList(QueryWrapper);
        return detailtablelist;
    }

    @Override
    //根据id删除数据
    public Integer deleteDocument(DetailTable detailTable) {
        LambdaQueryWrapper<DetailTable> QueryWrapper = new LambdaQueryWrapper<>();
        QueryWrapper.eq(DetailTable::getUserId, detailTable.getUserId());
        int deleteCount = startMapper.delete(QueryWrapper);
        return deleteCount;
    }
}
