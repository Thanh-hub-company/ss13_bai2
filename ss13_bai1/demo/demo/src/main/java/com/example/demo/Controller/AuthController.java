package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @GetMapping("/test")
    public String testPublicEndpoint(){
        return "Public Endpoint hoạt động thành công! Ai cũng có thể xem nội dung này.";
    }
}
