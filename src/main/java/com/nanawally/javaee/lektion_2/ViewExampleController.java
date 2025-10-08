package com.nanawally.javaee.lektion_2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewExampleController {

    private final TestService testService;

    // Constructor - MUST BE AUTOWIRED (1 param = autowiring isn't required)
    @Autowired
    public ViewExampleController(TestService testService) {
        this.testService = testService;
    }

    // What will this method ACTUALLY return?
    // ResponseBody != used (JSON)
    // What we know so far: it's not JSON, not Rest(API), and it works
    // with UI... what view?
    // Searching for document named "Hello" in resources
    @GetMapping("/hello")
    public String testView(){
        //return "<h1>Title: Hello World</h1>";
        return "Hello.html"; // .html is required (but can be excluded in Thymeleaf)
    }

}
