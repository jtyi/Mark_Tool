package com.baidu.demo.service.impl;

import com.baidu.demo.Mapper.BeginMapper;
import com.baidu.demo.entity.Type;
import com.baidu.demo.service.BeginService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BeginServiceImp extends ServiceImpl<BeginMapper, Type> implements BeginService {
}
