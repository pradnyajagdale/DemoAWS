package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @GetMapping("/ping")
    public String ping()
    {
        return "Order Ping() Ping";
    }
    @GetMapping("/single")
    public String getOrders()
    {
        return "Order GetOrders() GetOrders";
    }
}
