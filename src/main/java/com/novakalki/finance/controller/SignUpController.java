package com.novakalki.finance.controller;

import com.novakalki.finance.UserExistsException;
import com.novakalki.finance.model.User;
import com.novakalki.finance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.net.http.HttpResponse;

@Controller
@RequestMapping("/signup")
public class SignUpController {

    @Autowired
    private UserService userService;

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<String> signUpUser(@RequestBody User newUser) {
        try {
            userService.addNewUser(newUser);
        } catch (UserExistsException e) {
            return ResponseEntity.status(HttpStatus.)
        }

        return;
    }
}
