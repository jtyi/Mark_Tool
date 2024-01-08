package com.baidu.demo.controller;

import com.baidu.demo.common.Result;
import com.baidu.demo.request.RoadScenariosReq;
import com.baidu.demo.service.RoadScenariosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RoadScenariosController {

    @Autowired
    private RoadScenariosService roadScenariosService;

    @PostMapping("roadList")
    public Result<RoadScenariosReq> roadList(@RequestBody RoadScenariosReq req){
        RoadScenariosReq roadScenariosReq = roadScenariosService.roadList(req);//根据typeId和roadName返回所有gather场景
        return Result.success(roadScenariosReq);
    }
}
