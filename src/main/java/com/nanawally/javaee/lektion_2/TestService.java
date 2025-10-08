package com.nanawally.javaee.lektion_2;

import org.springframework.stereotype.Service;

@Service
public class TestService {

    /* Best Practices
    * Business Logic - goes here
    * Handles throwing exceptions
    * NEVER return ResponseEntity<> (Controllers handle this)
    * Dependency Injection with Repository - goes here
    *   AVOID using Repository inside Controllers
    *   Controllers should DI Services
    * NEVER use Mappings inside Services (Controllers only)
    * ALWAYS log inside Services (Controller logging is bad)
    * Service MUST be annotated with @Service
    * Abstraction through Services (must not always be implemented)
    * */

    // Service contains @Component. Why?
    /* What are Components and Beans?
    * Components == Beans (spring handled objects)
    * They're similar, but not identical
    * Components is for class level
    * @Bean is method level annotation
    * Beans are handled through Spring's lifecycle
    * Beans / Components are injected through Autowiring (DI) IoC Container
    * */

}
