package com.nanawally.javaee.lektion_2.uppgift2;

import org.springframework.stereotype.Service;

@Service
public interface StudentService {
    String getStudentInfo(Long id);
}
