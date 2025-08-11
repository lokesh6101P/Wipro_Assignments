package com.healthcare.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


import com.healthcare.service.AppointmentService;

public class MainApp {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        AppointmentService appointmentService = context.getBean("appointmentService", AppointmentService.class);

        String result = appointmentService.book("DOC101", "2025-04-10");
        System.out.println(result);

        String result2 = appointmentService.book("DOC101", "2025-04-12");
        System.out.println(result2);

	}

}
