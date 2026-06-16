package com.novakalki.finance.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api")
public class LoginController {
    @RequestMapping(path = "/login", method = RequestMethod.GET)
    @ResponseBody
    public String clientLogin(@RequestParam(defaultValue = "World") String name) {
        return String.format("Hello %s, please login", name);
    }
}
