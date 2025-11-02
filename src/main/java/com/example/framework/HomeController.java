package com.example.framework;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HomeController {

    @RequestMapping("/**")
    public String handleAll(HttpServletRequest request) {
        return "Sprint 1 : URL demandée = " + request.getRequestURI();
    }
}
