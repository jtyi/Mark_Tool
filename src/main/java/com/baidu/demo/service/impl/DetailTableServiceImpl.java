package com.baidu.demo.service.impl;

import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson2.util.DateUtils;
import com.baidu.demo.request.DetailTableReq;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baidu.demo.entity.DetailTable;
import com.baidu.demo.service.DetailTableService;
import com.baidu.demo.Mapper.DetailTableMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
* @author 14877
* @description 针对表【detail_table】的数据库操作Service实现
* @createDate 2023-12-18 14:33:24
*/
@Service
public class DetailTableServiceImpl extends ServiceImpl<DetailTableMapper, DetailTable>
    implements DetailTableService{
}




