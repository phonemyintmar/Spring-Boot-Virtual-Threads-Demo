package com.pm.virtual.controller;

import com.pm.virtual.service.DemoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class DemoController {

    private final DemoService demoService;

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    @GetMapping("/check-price")
    public String checkPrice(@RequestParam("mode") String mode) {
        if (mode.equals("vir")) {
            demoService.handleWithVirtualThread();
            return "handled with virtual thread successful";
        } else if (mode.equals("trad")) {
            demoService.handleWithoutVirtualThread();
            return "handled with os thread successful";
        } else {
            return "unknown mode";
        }
    }

}
