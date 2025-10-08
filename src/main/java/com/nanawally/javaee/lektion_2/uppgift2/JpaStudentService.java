package com.nanawally.javaee.lektion_2.uppgift2;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

// @Primary indicates that a bean should be given preference when multiple
// candidates are qualified to autowire a single-valued dependency
//@Primary
@Profile("prod")
@Service
public class JpaStudentService implements StudentService {

    @Override
    public String getStudentInfo(Long id){
        return "Hello from JPA (id = " + id + ")";
    }
}

// Den här körs först när den är annoterad med @Primary
