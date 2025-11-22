package setter_ID;

import org.springframework.stereotype.Component;

@Component
public class Sim {
	
	Sim()
	{
		System.out.println("Sim obj is created");
	}

	public void insert()
	{
	    System.out.println("Sim insert sucessfully");
	}
}
