package com.nandan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		userDao dao = context.getBean(userDao.class);
		dao.getData();

		ConfigurableApplicationContext cctxt = (ConfigurableApplicationContext) context;
		cctxt.close();
	}

}
