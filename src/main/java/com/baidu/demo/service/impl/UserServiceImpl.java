package com.baidu.demo.service.impl;

import com.baidu.demo.Mapper.StartMapper;
import com.baidu.demo.request.UserReq;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baidu.demo.entity.User;
import com.baidu.demo.service.UserService;
import com.baidu.demo.Mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author 14877
* @description 针对表【user(用户信息表)】的数据库操作Service实现
* @createDate 2023-12-18 14:33:24
*/
@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    @Autowired
    private UserMapper usermapper;
    @Autowired
    private StartMapper startMapper;
    @Override
    public boolean save(User user) {
        return false;
    }

    @Override//用户注册
    public Boolean getUserRegister(User user) {
        log.info("新增用户信息:{}",user.toString());//先根据传进来的username和与数据库对比，存在就失败，不存在就成功
        LambdaQueryWrapper<User> QueryWrapper = new LambdaQueryWrapper<>();
        QueryWrapper.eq(User::getUserName,user.getUserName())
                .or()
                .eq(User::getPhoneNo,user.getPhoneNo());//先查有没有对象
        Long userone = usermapper.selectCount(QueryWrapper);
        if(userone==0) {//等于0是没有查询到，进行注册
            usermapper.insert(user);
            return true;
        }
            return false;
    }


    //用户注册成功后，返回用户信息
    @Override
    public User getRegisterUserId(User user) {
        LambdaQueryWrapper<User> QueryWrapper = new LambdaQueryWrapper<>();
        QueryWrapper.eq(User::getPhoneNo,user.getPhoneNo())
                    .eq(User::getPassWord,user.getPassWord());
        User userone = usermapper.selectOne(QueryWrapper);
        return userone;
    }

    @Override//用户登录
    public User getUserLogin(User user) {
        LambdaQueryWrapper<User> QueryWrapper = new LambdaQueryWrapper<>();
        QueryWrapper.eq(User::getPhoneNo,user.getPhoneNo())
                    .eq(User::getPassWord,user.getPassWord())
                    .eq(User::getUserName,user.getUserName());//根据实体类对象（映射数据库）与传进来的Phone_no对比
        User userone = usermapper.selectOne(QueryWrapper);
        return userone;
    }
}




