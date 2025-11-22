package com.jsp.constructor_DI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Car {
    private Engine engine;
    @Autowired
    public Car(Engine engine)
    {
    	this.engine=engine;
    }
    public  Car()
    {
    	
    }
    
    public void move()
    {
    	engine.start();
    	System.out.println("Car is started moving");
    	System.out.println("engine :" + engine);
    }
}
