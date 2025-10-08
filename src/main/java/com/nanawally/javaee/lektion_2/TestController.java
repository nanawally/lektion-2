package com.nanawally.javaee.lektion_2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
// Types that carry this annotation are treated as controllers where
// @RequestMapping methods assume @ResponseBody semantics by default.
@RequestMapping("/api/v1/test") // Subsequent mappings receive this Endpoint (default json)
public class TestController {

    // GetMapping didn't use to exist in prior spring version
    @GetMapping("/banana") // localhost:8080/api/v1/test/banana (inherits requestmapping endpoint)
    public void test(){}

}
