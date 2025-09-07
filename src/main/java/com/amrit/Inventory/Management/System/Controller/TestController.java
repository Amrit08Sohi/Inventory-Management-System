package com.amrit.Inventory.Management.System.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/public")
    public String publicEp() {
        return "Hello from public endpoint";
    }

    @GetMapping("/private")
    @PreAuthorize("hasAuthority('MANAGER')")
    public String privateEp() {
        return "Hello from private endpoint";
    }
}
