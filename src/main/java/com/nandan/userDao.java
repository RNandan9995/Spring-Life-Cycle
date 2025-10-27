package com.nandan;

import org.springframework.stereotype.Component;

@Component
public class userDao {

	public void getData() {
		System.out.println("Get data from DB..!!");
	}

	
	public void destroy() throws Exception {
		System.out.println("Destroy method executed");
	}

	
	public void init() throws Exception {
		System.out.println("In it method Executed");
	}

}
