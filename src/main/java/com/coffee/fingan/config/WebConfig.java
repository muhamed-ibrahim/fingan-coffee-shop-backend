package com.coffee.fingan.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerTypePredicate;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // add prefix before each path controller
    public void configurePathMatch(PathMatchConfigurer configurer){
        configurer.addPathPrefix("/api", HandlerTypePredicate.forBasePackage("com.coffee.fingan.controller"));

    }
}
