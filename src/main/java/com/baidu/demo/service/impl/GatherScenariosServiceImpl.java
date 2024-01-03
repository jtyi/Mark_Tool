package com.baidu.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baidu.demo.entity.GatherScenarios;
import com.baidu.demo.service.GatherScenariosService;
import com.baidu.demo.Mapper.GatherScenariosMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 14877
* @description 针对表【gather_scenarios(采集场景表)】的数据库操作Service实现
* @createDate 2023-12-18 14:33:24
*/
@Service
public class GatherScenariosServiceImpl extends ServiceImpl<GatherScenariosMapper, GatherScenarios>
    implements GatherScenariosService{
    @Autowired
    private GatherScenariosMapper gatherScenariosMapper;
    @Override
    public List<GatherScenarios> getGather(GatherScenarios gatherScenarios) {
        LambdaQueryWrapper<GatherScenarios> QueryWrapper = new LambdaQueryWrapper<>();
        //根据Road的id来查询Gather数据,一个id对应多个数据
        QueryWrapper.eq(GatherScenarios::getRoadId,gatherScenarios.getRoadId());
        //根据查询条件，查询Gather的所有场景放list中
        List<GatherScenarios> gatherlist = gatherScenariosMapper.selectList(QueryWrapper);
        return gatherlist;
    }
}




