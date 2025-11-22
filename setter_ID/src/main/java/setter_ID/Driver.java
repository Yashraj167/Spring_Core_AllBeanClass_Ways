package setter_ID;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext  ac=new AnnotationConfigApplicationContext(Confi.class);
		
		Mobile bean = ac.getBean(Mobile.class);
		bean.on();
	}

}
