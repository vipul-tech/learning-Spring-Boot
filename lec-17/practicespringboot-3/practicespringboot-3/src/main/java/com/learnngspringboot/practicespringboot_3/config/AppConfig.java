package com.learnngspringboot.practicespringboot_3.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.learnngspringboot.practicespringboot_3.filter.MyFilter1;
import com.learnngspringboot.practicespringboot_3.filter.MyFilter2;
import com.learnngspringboot.practicespringboot_3.interceptor.MyCustomInterceptor;
import com.learnngspringboot.practicespringboot_3.interceptor.MyCustomInterceptor3;

@Configuration
public class AppConfig implements WebMvcConfigurer {
	
	private final MyCustomInterceptor myCustomInterceptor;
	
	private final MyCustomInterceptor3 myCustomInterceptor3;

	public AppConfig(MyCustomInterceptor myCustomInterceptor, MyCustomInterceptor3 myCustomInterceptor3) {
		this.myCustomInterceptor = myCustomInterceptor;
		this.myCustomInterceptor3 = myCustomInterceptor3;
	}
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(myCustomInterceptor)
				.addPathPatterns("/api/*")
				.excludePathPatterns("/api/updateUser","/api/deleteUser");
		
		registry.addInterceptor(myCustomInterceptor3)
		.addPathPatterns("/api/*")
		.excludePathPatterns("/api/updateUser");
	}
	
	@Bean
	public FilterRegistrationBean<MyFilter1> myFirstFilter(){
		FilterRegistrationBean<MyFilter1> filterRegistrationBean = new FilterRegistrationBean<>();
		filterRegistrationBean.setFilter(new MyFilter1());
		filterRegistrationBean.addUrlPatterns("/*");
		filterRegistrationBean.setOrder(1);
		return filterRegistrationBean;
	}
	
	@Bean
	public FilterRegistrationBean<MyFilter2> mySecondFilter(){
		FilterRegistrationBean<MyFilter2> filterRegistrationBean = new FilterRegistrationBean<>();
		filterRegistrationBean.setFilter(new MyFilter2());
		filterRegistrationBean.addUrlPatterns("/*");
		filterRegistrationBean.setOrder(2);
		return filterRegistrationBean;
	}

}
