package com.qsp.Smart_Bus_Pass.controller;

import org.springframework.web.bind.annotation.*;

import com.qsp.Smart_Bus_Pass.entity.BusPass;
import com.qsp.Smart_Bus_Pass.services.BusPassServices;

@RestController
@RequestMapping("/buspass")
public class BusPassController {

    private BusPassServices service;  

    public BusPassController(BusPassServices service) {
        this.service = service;
    }

    @PostMapping("/apply/{name}")
    public BusPass applyPass(@PathVariable String name) {
        return service.applyPass(name);  
    }

    @GetMapping("/validate/{id}")
    public String validatePass(@PathVariable Long id) {
        return service.validatePass(id);  
    }
}
