package com.nanawally.javaee.lektion_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Lektion2Application {
	public static void main(String[] args) {
		ApplicationContext apc = SpringApplication.run(Lektion2Application.class, args);

        // ApplicationContext (Bean factory methods for accessing application components) IoC
        ApplicationContext context = new AnnotationConfigApplicationContext(
                TestConfig.class
        );

        Student student = context.getBean("testStudentCreation", Student.class);

        System.out.println(student.getUsername());

        // Get ALL beans in IoC (Spring)
        for (String s: apc.getBeanDefinitionNames()) {
            System.out.println(s);
        }
	}

}
