package com.invoiceease.config;
import org.springframework.context.annotation.ComponentScan;import org.springframework.context.annotation.Configuration;import org.springframework.orm.jpa.support.OpenEntityManagerInViewInterceptor;import org.springframework.web.servlet.config.annotation.*;
@Configuration @EnableWebMvc @ComponentScan("com.invoiceease.controller")
public class WebConfig implements WebMvcConfigurer {
 @Override public void configureViewResolvers(ViewResolverRegistry r){r.jsp("/WEB-INF/views/",".jsp");}
 @Override public void addResourceHandlers(ResourceHandlerRegistry r){r.addResourceHandler("/assets/**").addResourceLocations("/assets/");}
 @Override public void addInterceptors(InterceptorRegistry registry){registry.addWebRequestInterceptor(new OpenEntityManagerInViewInterceptor());}
}