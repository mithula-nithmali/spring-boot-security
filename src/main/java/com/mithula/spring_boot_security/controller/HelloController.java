package com.mithula.spring_boot_security.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@RestController
public class HelloController {

    @GetMapping("/")
    public String sayHello(HttpServletRequest request){
        return "hi"+request.getSession().getId();
    }
}
