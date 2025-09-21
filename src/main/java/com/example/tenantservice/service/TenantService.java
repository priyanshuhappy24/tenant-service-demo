package com.example.tenantservice.service;

import com.example.tenantservice.dto.TenantDto;
import com.example.tenantservice.entity.Tenant;

public interface TenantService {
    Tenant createTenant(TenantDto dto);
}