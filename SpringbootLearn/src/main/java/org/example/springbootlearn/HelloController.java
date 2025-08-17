package org.example.springbootlearn;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //表明当前类是一个请求处理类
public class HelloController {
    @RequestMapping("/hello")
    public String hello(String name) {
        return "Hello"+ name+"!";

    }

}
