package com.jsp.constructor_DI;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(Confi.class);
		Car car = ac.getBean(Car.class);
		car.move();
	}
}