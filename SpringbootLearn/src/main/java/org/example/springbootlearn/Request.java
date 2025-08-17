package org.example.springbootlearn;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Request {
    @RequestMapping("/request")
    public void getRequest(HttpServletRequest httpServletRequest)
    {
        String method = httpServletRequest.getMethod();
        System.out.println("请求方式：" + method);
        String requestURI = httpServletRequest.getRequestURI();
        System.out.println("请求路径：" + requestURI);
        String path = httpServletRequest.getRequestURL().toString();
        System.out.println("请求路径：" + path);
        // 获取请求参数
        String name = httpServletRequest.getParameter("name");
        System.out.println("请求参数：" + name);
    }
}
