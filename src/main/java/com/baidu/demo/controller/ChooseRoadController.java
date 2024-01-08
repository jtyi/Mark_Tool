package com.baidu.demo.controller;

import com.baidu.demo.common.Result;
import com.baidu.demo.entity.RoadScenarios;
import com.baidu.demo.entity.Type;
import com.baidu.demo.request.RoadScenariosReq;
import com.baidu.demo.service.RoadScenariosService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/Choose")//选择road
public class ChooseRoadController {
    @Autowired
    private RoadScenariosService roadScenariosService;
    @PostMapping("road")//选择采集路段,应该传入typeid查询全部场景
    public Result<List<RoadScenarios>> ChooseRoad(@RequestBody RoadScenarios roadScenarios){
        RoadScenarios roadList = (RoadScenarios) roadScenariosService.getRoadList(roadScenarios);
        return Result.success(Collections.singletonList(roadList));
    }
}
