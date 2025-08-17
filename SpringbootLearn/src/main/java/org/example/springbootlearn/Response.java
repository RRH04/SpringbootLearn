package org.example.springbootlearn;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Response {
    @RequestMapping("/response")
    public void getResponse(HttpServletResponse httpServletResponse)
    {
        int status = httpServletResponse.getStatus();
        System.out.println("状态码：" + status);

    }
}
