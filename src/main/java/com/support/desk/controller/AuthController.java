package com.support.desk.controller;


import com.support.desk.dto.JwtResponse;
import com.support.desk.dto.UserRegistrationDTO;
import com.support.desk.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    AuthService authService;
    @PostMapping("/signin")
    public ResponseEntity<JwtResponse> login(@RequestBody UserRegistrationDTO userDto)
    {
        return new ResponseEntity<>(authService.login(userDto), HttpStatus.OK);
    }

}
