package com.example.framework;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<FrontFilter> frontFilter() {
        FilterRegistrationBean<FrontFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new FrontFilter());
        registrationBean.addUrlPatterns("/*");
        return registrationBean;
    }
}
