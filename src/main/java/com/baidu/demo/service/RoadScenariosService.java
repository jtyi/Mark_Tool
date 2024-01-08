package com.baidu.demo.service;

import com.baidu.demo.entity.RoadScenarios;
import com.baidu.demo.request.RoadScenariosReq;
import com.baidu.demo.request.TypeReq;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 14877
* @description 针对表【road_scenarios(路况场景表)】的数据库操作Service
* @createDate 2023-12-18 14:33:24
*/
public interface RoadScenariosService extends IService<RoadScenarios> {

    RoadScenariosReq roadList(RoadScenariosReq req);

    List<RoadScenarios> getRoadList(RoadScenarios roadScenarios);
}
