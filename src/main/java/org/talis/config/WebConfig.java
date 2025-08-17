package org.talis.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.talis.interceptor.TokenInteceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private TokenInteceptor tokenInteceptor;
    public void  addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(tokenInteceptor)
                .addPathPatterns("/**")//拦截所有请求
                .excludePathPatterns("/login");
    }
}
