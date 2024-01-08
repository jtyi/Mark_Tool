package com.baidu.demo.service;

import com.baidu.demo.entity.User;
import com.baidu.demo.request.UserReq;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 14877
* @description 针对表【user(用户信息表)】的数据库操作Service
* @createDate 2023-12-18 14:33:24
*/
public interface UserService extends IService<User> {

    User getUserLogin(User user);

    Boolean getUserRegister(User user);

    User getRegisterUserId(User user);

}
