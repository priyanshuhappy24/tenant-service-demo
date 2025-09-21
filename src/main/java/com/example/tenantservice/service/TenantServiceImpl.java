package com.example.tenantservice.service;

import com.example.tenantservice.dto.TenantDto;
import com.example.tenantservice.entity.Tenant;
import com.example.tenantservice.repository.TenantRepository;
import org.springframework.stereotype.Service;

@Service
public class TenantServiceImpl implements TenantService {

    private final TenantRepository repository;

    public TenantServiceImpl(TenantRepository repository) {
        this.repository = repository;
    }

    @Override
    public Tenant createTenant(TenantDto dto) {
        Tenant tenant = new Tenant();
        tenant.setName(dto.getName());
        tenant.setEmail(dto.getEmail());
        tenant.setMobileNumber(dto.getMobileNumber());
        return repository.save(tenant);
    }
}