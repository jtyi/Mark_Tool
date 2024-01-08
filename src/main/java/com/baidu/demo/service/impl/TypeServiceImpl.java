package com.baidu.demo.service.impl;

import com.baidu.demo.entity.RoadScenarios;
import com.baidu.demo.request.TypeReq;
import com.baidu.demo.service.RoadScenariosService;
import com.baidu.demo.util.Tools;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baidu.demo.entity.Type;
import com.baidu.demo.service.TypeService;
import com.baidu.demo.Mapper.TypeMapper;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
* @author 14877
* @description 针对表【type(类型表)】的数据库操作Service实现
* @createDate 2023-12-18 14:33:24
*/
@Service
public class TypeServiceImpl extends ServiceImpl<TypeMapper, Type>
    implements TypeService{

    @Autowired
    private RoadScenariosService roadScenariosService;
    @Autowired
    private TypeMapper typeMapper;

    @Override
    public TypeReq sceneList(TypeReq req) {
        ArrayList<RoadScenarios> roadScenariosList = new ArrayList<>();
        TypeReq typeReq = new TypeReq();
        LambdaQueryWrapper<Type> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Type::getTypeName,req.getTypeName());
        Type type = this.getOne(queryWrapper);
        typeReq.setId(type.getId());
        typeReq.setTypeName(type.getTypeName());
        LambdaQueryWrapper<RoadScenarios> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RoadScenarios::getTypeId,type.getId());
        List<RoadScenarios> list = roadScenariosService.list(wrapper);
        if (!Tools.isBlank(list)){
            for (RoadScenarios roadScenarios : list){
                RoadScenarios road = new RoadScenarios();
                road.setId(roadScenarios.getId());
                road.setRoadName(roadScenarios.getRoadName());
                road.setTypeId(roadScenarios.getTypeId());
                roadScenariosList.add(road);
            }
            typeReq.setRoadScenariosList(roadScenariosList);
        }
        return typeReq;//返回type,包括type的id，name，以及根据type的id查询到的所有road
    }

    //用户登录或注册后，返回全部type数据
    @Override
    public List<Type> selectAllType() {
        LambdaQueryWrapper<Type> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Type::getId, 1)
                    .or()
                     .eq(Type::getId, 2);
        List<Type> types = typeMapper.selectList(queryWrapper);
        return types;
    }
}




