package com.baidu.demo.controller;

import com.baidu.demo.common.Result;
import com.baidu.demo.entity.GatherScenarios;
import com.baidu.demo.service.GatherScenariosService;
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
@RequestMapping("/Choose")//选择采集场景
public class GatherController {
    @Autowired
    GatherScenariosService gatherScenariosService;

    @GetMapping("gather")//选择采集场景,应该传入roidid查询全部场景
    public Result<List<GatherScenarios>> ChooseGather(@RequestBody GatherScenarios gatherscenarios){
        List<GatherScenarios> gatherList = gatherScenariosService.getGather(gatherscenarios);
        return Result.success(gatherList);
    }
}
