package com.sms.controller;

import com.sms.dto.LoginRequestDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(
            @RequestBody
            LoginRequestDTO request){

        if("admin".equals(request.getUsername())
                &&
                "admin123".equals(request.getPassword())){

            return "Login Successful";
        }

        throw new RuntimeException(
                "Invalid Credentials");
    }
}