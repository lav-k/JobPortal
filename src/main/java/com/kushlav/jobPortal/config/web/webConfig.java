package com.kushlav.jobPortal.config.web;


import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class webConfig implements WebMvcConfigurer {

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer){
        WebMvcConfigurer.super.configureApiVersioning(configurer);
        configurer.useMediaTypeParameter(MediaType.parseMediaType("application/vnd.kushlav.json"), "v").addSupportedVersions("1.0","2.0","3.0").setDefaultVersion("1.0");
    }

    public void configurePathMatch(PathMatchConfigurer configurer){
        configurer.addPathPrefix("/api", controllerType -> true);
    }

//    @Override
//    public void addCorsMappings(CorsRegistry registry){
//        registry.addMapping("/api/**")
//                .allowedOrigins("http://localhost:5173")
//                .allowedHeaders("*")
//                .allowedMethods("*")
//                .exposedHeaders("*")
//                .allowCredentials(true).maxAge(3600);
//    }
}
