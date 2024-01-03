package com.baidu.demo.controller;

import com.baidu.demo.common.Result;
import com.baidu.demo.entity.Type;
import com.baidu.demo.service.BeginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/running")//开始按钮，传2D/3D
public class BeginControllerOperate {
    @Autowired
    private BeginService beginService;
    @GetMapping ("begin")//点击开始操作按钮，传type查寻type数据(2D/3D)并返回
    public Result<List<Type>> begin(){
        List<Type> list = beginService.list();
        return Result.success(list);
    }
}
