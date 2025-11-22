package com.jsp.constructor_DI;

import org.springframework.stereotype.Component;

@Component
public class Engine
{
     
		public Engine() 
		{
			System.out.println("Engine object is created");
		}
		public void start()
		{
			System.out.println("Engine is started....");
			System.out.println("Car is started moving");
			
		}
		
	}

