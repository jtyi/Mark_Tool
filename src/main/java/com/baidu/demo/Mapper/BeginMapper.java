package com.baidu.demo.Mapper;

import com.baidu.demo.entity.Type;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Repository
@Mapper
public interface BeginMapper extends BaseMapper<Type> {

}
