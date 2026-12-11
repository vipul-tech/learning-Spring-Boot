package com.learnngspringboot.practicespringboot_3.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.learnngspringboot.practicespringboot_3.interceptor.MyCustomInterceptor;

@Configuration
public class AppConfig implements WebMvcConfigurer {
	
	private final MyCustomInterceptor myCustomInterceptor;

	public AppConfig(MyCustomInterceptor myCustomInterceptor) {
		this.myCustomInterceptor = myCustomInterceptor;
	}
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(myCustomInterceptor)
				.addPathPatterns("/api/*")
				.excludePathPatterns("/api/updateUser","/api/deleteUser");
	}

}
