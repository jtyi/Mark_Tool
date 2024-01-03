package com.baidu.demo.service;

import com.baidu.demo.entity.GatherScenarios;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 14877
* @description 针对表【gather_scenarios(采集场景表)】的数据库操作Service
* @createDate 2023-12-18 14:33:24
*/
public interface GatherScenariosService extends IService<GatherScenarios> {

    List<GatherScenarios> getGather(GatherScenarios gatherScenarios);
}
