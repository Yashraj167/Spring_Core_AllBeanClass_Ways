package setter_ID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Mobile {
	
	Sim  sim;
     Mobile()
     {
    	 System.out.println("Mobile obj is created");
     }
     @Autowired
     void setSim(Sim sim)
     {
    	 this.sim=sim;
     }
     public void on()
     {
    	 sim.insert();
    	 System.out.println("Mobile is on");
     }
}
