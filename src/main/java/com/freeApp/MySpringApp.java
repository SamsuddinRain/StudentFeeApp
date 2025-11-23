package com.freeApp;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MySpringApp {

	public static void main(String[] args) {

		ClassPathXmlApplicationContext context = new
				ClassPathXmlApplicationContext("config.xml");
		
		Student s = context.getBean("student",Student.class);
		System.out.println("Name : "+s.getStudentName());
		System.out.println("Original Amount : "+s.getOriginalFee());
		
		StudentFeeService service = context.getBean("studentFeeService",StudentFeeService.class);

		int result = service.calculateFinalFee();
		System.out.println("After discount Fee is : "+result);
		
		

	}

}
