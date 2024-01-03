package com.baidu.demo.service.impl;

import com.baidu.demo.Mapper.GatherScenariosMapper;
import com.baidu.demo.Mapper.GenerateDocumentMapper;
import com.baidu.demo.entity.DetailTable;
import com.baidu.demo.entity.GatherScenarios;
import com.baidu.demo.service.GenerateDocumentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class GenerateDocumentServiceImpl extends ServiceImpl<GenerateDocumentMapper, DetailTable> implements GenerateDocumentService {
}
