package com.baidu.demo.controller;

import com.baidu.demo.common.Result;
import com.baidu.demo.request.TypeReq;
import com.baidu.demo.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TypeController {

    @Autowired
    private TypeService typeService;

    @PostMapping("sceneList")
    public Result<TypeReq> sceneList(@RequestBody TypeReq req){
        TypeReq typeReq = typeService.sceneList(req);//传入typeName进行判断
        return  Result.success(typeReq);//返回type,包括type的id，name，以及根据type的id查询到的所有road
    }
}
