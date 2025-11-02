package com.example.framework;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<FrontFilter> loggingFilter() {
        FilterRegistrationBean<FrontFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new FrontFilter());
        registrationBean.addUrlPatterns("/*"); // Filtrer toutes les URLs
        registrationBean.setOrder(1); // priorité du filtre

        return registrationBean;
    }
}
