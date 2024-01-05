package com.baidu.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
/**
 * 配置类，注册web层相关组件
 */
@Configuration
@Slf4j
public class WebMvcConfig extends WebMvcConfigurationSupport {
    /*

    开启静态资源映射，访问目录下的web文件
     */
        @Bean
        public Docket docket1 () {
            log.info("准备生成接口文档...");
            ApiInfo apiInfo = new ApiInfoBuilder()
                    .title("打标工具项目接口文档")
                    .version("2.0")
                    .description("打标工具项目接口文档")
                    .build();

            Docket docket = new Docket(DocumentationType.SWAGGER_2)
                    .groupName("接口")
                    .apiInfo(apiInfo)
                    .select()
                    //指定生成接口需要扫描的包
                    .apis(RequestHandlerSelectors.basePackage("com.baidu.demo"))
                    .paths(PathSelectors.any())
                    .build();

            return docket;
        }

        /**
         * 设置静态资源映射，主要是访问接口文档（html、js、css）
         * @param registry
         */
        @Override
        protected void addResourceHandlers (ResourceHandlerRegistry registry){
            log.info("开始设置静态资源映射...");
            registry.addResourceHandler("/doc.html").addResourceLocations("classpath:/META-INF/resources/");
            registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
        }

}
