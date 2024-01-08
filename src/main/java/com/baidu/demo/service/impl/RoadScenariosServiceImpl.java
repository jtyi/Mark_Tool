package com.baidu.demo.service.impl;

import com.baidu.demo.entity.GatherScenarios;
import com.baidu.demo.request.RoadScenariosReq;
import com.baidu.demo.service.GatherScenariosService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baidu.demo.entity.RoadScenarios;
import com.baidu.demo.service.RoadScenariosService;
import com.baidu.demo.Mapper.RoadScenariosMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
* @author 14877
* @description 针对表【road_scenarios(路况场景表)】的数据库操作Service实现
* @createDate 2023-12-18 14:33:24
*/
@Service
public class RoadScenariosServiceImpl extends ServiceImpl<RoadScenariosMapper, RoadScenarios>
    implements RoadScenariosService{

    @Autowired
    private GatherScenariosService gatherScenariosService;

    @Autowired
    private RoadScenariosMapper roadScenariosMapper;

    @Override
    public RoadScenariosReq roadList(RoadScenariosReq req) {
        RoadScenariosReq roadScenariosReq = new RoadScenariosReq();
        ArrayList<GatherScenarios> scenariosArrayList = new ArrayList<>();
        LambdaQueryWrapper<RoadScenarios> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RoadScenarios::getRoadName,req.getRoadName())
                .eq(RoadScenarios::getTypeId,req.getTypeId());
        RoadScenarios scenarios = this.getOne(wrapper);
        if (scenarios!=null){
            roadScenariosReq.setId(scenarios.getId());
            roadScenariosReq.setRoadName(scenarios.getRoadName());
            roadScenariosReq.setTypeId(scenarios.getTypeId());
            LambdaQueryWrapper<GatherScenarios> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(GatherScenarios::getRoadId,scenarios.getId());
            List<GatherScenarios> list = gatherScenariosService.list(queryWrapper);
            for (GatherScenarios gatherScenarios : list){
                GatherScenarios gather = new GatherScenarios();
                gather.setId(gatherScenarios.getId());
                gather.setGatherName(gatherScenarios.getGatherName());
                gather.setRoadId(gatherScenarios.getRoadId());
                scenariosArrayList.add(gather);
            }
            roadScenariosReq.setGatherScenariosList(scenariosArrayList);
        }
        return roadScenariosReq;
    }

    @Override
    public List<RoadScenarios> getRoadList(RoadScenarios roadScenarios) {
        LambdaQueryWrapper <RoadScenarios> QueryWrapper = new LambdaQueryWrapper<>();
        //根据Type的id来查询road数据,一个id对应多个数据
        QueryWrapper.eq(RoadScenarios::getTypeId,roadScenarios.getTypeId());
        //根据查询条件，查询road的所有场景放list中
        List<RoadScenarios> roadlist = roadScenariosMapper.selectList(QueryWrapper);
        return roadlist;
    }
}




