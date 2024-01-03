package com.baidu.demo.Mapper;

import com.baidu.demo.entity.DetailTable;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
/**
 * @author 14877
 * @description 针对表【detail_table】的数据库操作Mapper
 * @createDate 2023-12-18 14:33:24
 * @Entity com.baidu.demo.entity.DetailTable
 */
@Mapper
public interface StartMapper extends BaseMapper<DetailTable> {
}
