package com.viptechhub.practicespringboot_2.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

//@Component
public class UserService {

	@Async	//or
//	@Async("myThreadPoolExecutor")
	public void asyncMethodTest() {
		System.out.println("inside asyncMethodTest : " + Thread.currentThread().getName());
		try {
			Thread.sleep(50000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
