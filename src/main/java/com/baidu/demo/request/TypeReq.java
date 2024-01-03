package com.baidu.demo.request;

import com.baidu.demo.entity.RoadScenarios;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.List;

@Data
public class TypeReq {

    /**
     * 主键自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 类型名称
     */
    private String typeName;

    /**
     * user表id
     */
    private Long userId;

    private List<RoadScenarios> roadScenariosList;
}
