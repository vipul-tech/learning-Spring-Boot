package com.viptechhub.practicespringboot_2.config;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;

import com.viptechhub.practicespringboot_2.config.AppConfig3.CustomThreadFactory;

//@Configuration
public class AppConfig4 implements AsyncConfigurer{
	
	private ThreadPoolExecutor poolExecutor;
	
	@Override
	public synchronized Executor getAsyncExecutor() {
		if(poolExecutor == null) {
			int minPoolSize = 2;
	        int maxPoolSize = 4;
	        int queueSize = 3;

	        ThreadPoolExecutor poolExecutor =
	                new ThreadPoolExecutor(
	                        minPoolSize,
	                        maxPoolSize,
	                        1,
	                        TimeUnit.HOURS,
	                        new ArrayBlockingQueue<>(queueSize),
	                        new CustomThreadFactory()
	                );

		}
		return poolExecutor;
	}

}
