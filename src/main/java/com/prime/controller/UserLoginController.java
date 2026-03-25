package com.prime.controller;

import com.prime.dto.LoginRequestDto;
import com.prime.dto.MessageDto;
import com.prime.service.ChatService;
import com.prime.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
public class UserLoginController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private ChatService chatService;
    @PostMapping("/login")
    private ResponseEntity<?> login(@RequestBody LoginRequestDto login){
        //return new ResponseEntity<>("hi", HttpStatus.OK);
        return loginService.login(login);
    }

    @PostMapping("/planTrip")
    private ResponseEntity<?> plan(@RequestBody MessageDto plan){
        return new ResponseEntity<>( chatService.getReply(plan.getMessage()), HttpStatus.OK);
    }
}
