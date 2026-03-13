package com.shopee.example.shopee.controllers;

import com.shopee.example.shopee.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {

    @GetMapping("/hello")
    public ApiResponse sayHello() {
        return new ApiResponse(200,"Hello from Shopee!");
    }
}