package com.example.tenantservice.controller;

import com.example.tenantservice.dto.TenantDto;
import com.example.tenantservice.entity.Tenant;
import com.example.tenantservice.service.TenantService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantService service;

    public TenantController(TenantService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Tenant createTenant(@RequestBody TenantDto dto) {
        return service.createTenant(dto);
    }
}