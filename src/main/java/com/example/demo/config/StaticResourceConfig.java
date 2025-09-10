package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 映射 /images/uploaded/** 请求到本地文件系统目录
        registry.addResourceHandler("/images/uploaded/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/src/main/resources/static/images/uploaded/");
    }
}
