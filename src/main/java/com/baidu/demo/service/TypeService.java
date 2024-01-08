package com.baidu.demo.service;

import com.baidu.demo.entity.Type;
import com.baidu.demo.request.TypeReq;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 14877
* @description 针对表【type(类型表)】的数据库操作Service
* @createDate 2023-12-18 14:33:24
*/
public interface TypeService extends IService<Type> {

    TypeReq sceneList(TypeReq req);

    List<Type> selectAllType();
}
