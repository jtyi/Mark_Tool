package com.baidu.demo.controller;

import com.baidu.demo.common.Result;
import com.baidu.demo.entity.DetailTable;
import com.baidu.demo.service.StartService;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/generateDocument")//用来最后生成文档
public class SelectTimeDocument {
    //前端发来user_id,begintime,endtime去detial_table表根据user_id查数据并在时间范围内，并转化成excel表格
    @Autowired
    private StartService startService;
    @GetMapping("selectexport")//生成导出json文档
    public Result<String> generate(HttpServletResponse response, @RequestParam(name = "startDate") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date beginTime,@RequestParam(value = "userId" ) Long userId,  @RequestParam(name = "endDate") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime) throws IOException {
        //根据用户id查询所有数据
        //把session的用户id取出来

        //把前端传来的字符串类型转化为Date类型
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //Date beginDate = dateFormat.parse(beginTime);
        //Date endDate = dateFormat.parse(endTime);

        if(beginTime.getTime() >= endTime.getTime()){//判断起始时间如果大于等于结束时间，则返回错误消息
            return Result.error("生成失败,请输入正确的时间范围");
        }

        List<DetailTable> detailtablelist = startService.getSelectDocument(userId,beginTime,endTime);//获取想要的时间段


        response.setCharacterEncoding("UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=Document.xlsx");
        //response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        //定义excel表格
        XSSFWorkbook excel = new XSSFWorkbook();
        //创建第一个页面
        XSSFSheet sheet = excel.createSheet("数据采集");
        //创建表格第一行
        XSSFRow row = sheet.createRow(0);
        //在第一行创建表格并写入内容
        row.createCell(0).setCellValue("用户名");
        row.createCell(1).setCellValue("一级类别");
        row.createCell(2).setCellValue("主要类别");
        row.createCell(3).setCellValue("采集场景");
        row.createCell(4).setCellValue("开始时间");
        row.createCell(5).setCellValue("结束时间");
        row.createCell(6).setCellValue("时间间隔");


        for (int i = 0; i < detailtablelist.size(); i++) {
            XSSFRow row1 = sheet.createRow(i+1);//创建第二行
            row1.createCell(0).setCellValue(detailtablelist.get(i).getUserName());
            row1.createCell(1).setCellValue(detailtablelist.get(i).getTypeName());
            row1.createCell(2).setCellValue(detailtablelist.get(i).getRoadName());
            row1.createCell(3).setCellValue(detailtablelist.get(i).getGatherName());

            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-dd HH:mm:ss");
            if(detailtablelist.get(i).getBeginTime()!=null) {
                String formatStart = simpleDateFormat.format(detailtablelist.get(i).getBeginTime());
                row1.createCell(4).setCellValue(formatStart);
            }else {
                row1.createCell(4).setCellValue("null");
            }
            //row1.createCell(4).setCellValue(detailtablelist.get(i).getBeginTime());
            if(detailtablelist.get(i).getEndTime()!=null) {
                String formatEnd = simpleDateFormat.format(detailtablelist.get(i).getEndTime());
                row1.createCell(5).setCellValue(formatEnd);
            }else {
                row1.createCell(5).setCellValue("null");
            }
            //row1.createCell(5).setCellValue(detailtablelist.get(i).getEndTime());
            row1.createCell(6).setCellValue(detailtablelist.get(i).getRecoadTime());
        }


        ServletOutputStream outputStream = response.getOutputStream();
        excel.write(outputStream);
        outputStream.flush();
        //关闭资源
        outputStream.close();
        //fileOutputStream.close();
        excel.close();

        return Result.success("导出成功");
    }
}