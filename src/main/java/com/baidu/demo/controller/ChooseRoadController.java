package com.baidu.demo.controller;

import com.baidu.demo.common.Result;
import com.baidu.demo.entity.RoadScenarios;
import com.baidu.demo.service.RoadScenariosService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/Choose")//选择road
public class ChooseRoadController {
    @Autowired
    private RoadScenariosService roadScenariosService;
    @GetMapping("road")//选择采集路段,应该传入typeid查询全部场景
    public Result <List<RoadScenarios>>ChooseRoad(@RequestBody RoadScenarios roadScenarios){
        LambdaQueryWrapper<RoadScenarios> QueryWrapper = new LambdaQueryWrapper<>();
        //根据Type的id来查询road数据,一个id对应多个数据
        QueryWrapper.eq(RoadScenarios::getTypeId,roadScenarios.getTypeId());
        //根据查询条件，查询road的所有场景放list中
        List<RoadScenarios> roadlist = roadScenariosService.list(QueryWrapper);

        //Roadscenarios roadlist1 = chooseRoadService.getRoad(roadScenarios);
        return Result.success(roadlist);
    }
}
