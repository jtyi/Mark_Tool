package com.baidu.demo.controller;

import com.baidu.demo.common.Result;
import com.baidu.demo.entity.User;
import com.baidu.demo.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/User")//用户登录注册
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 员工登录
     * @return
     */
   @PostMapping ("login")
   //HttpServletREquest:把id存到session，可以获取登录用户信息
   public Result<Object> Userlogin(HttpServletRequest request,HttpSession session,@RequestBody User user){
       User userone = userService.getUserLogin(user);//去数据库查找数据，放入userone中
       if(userone==null){//userone为空，说明没有查到对象
           return Result.error("登录失败");
       }

           //登录成功后，把用户名及用户id存到detail_table表
            //startService.setLoginUser(userone);
            return Result.success(userone);
   }

    /**
    *用户退出功能
    */

    @GetMapping("logout")
    public Result<String> logout(HttpServletRequest request){
        request.getSession().removeAttribute("User");
        return Result.success("退出成功");
    }




       @PostMapping("register")
    public Result<User> Register(HttpSession session,@RequestBody User user){//前端传用户名，账户密码
            Boolean bool1 = userService.getUserRegister(user);
            if(bool1){//userone为true，说明没有查到对象,可以注册
                //注册成功后，根据用户去数据库查找数据，并返回给前端，包含id
                User registerUserId = userService.getRegisterUserId(user);
                //同时把用户名及用户id存到detaile表
                //startService.setRegister(user);
                return Result.success(registerUserId);
            }else {
                return Result.error("注册失败");
            }
        }
}
