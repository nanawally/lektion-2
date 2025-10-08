package com.nanawally.javaee.lektion_2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestConfig {

    /* @Configuration
    * Expects one or more @Bean methods
    * Avoids declaring new instantiated objects
    * Works directly w IoC Container
    * */

    // Adds new Bean to IoC Container (Spring)
    @Bean
    public Student testStudentCreation() {
        return new Student("Benny");
    }

}
