package com.hugo.igalab.access.role.controller;

import com.hugo.igalab.access.role.dto.BusinessRoleResponse;
import com.hugo.igalab.access.role.dto.CreateBusinessRoleRequest;
import com.hugo.igalab.access.role.service.BusinessRoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/business-roles")
public class BusinessRoleController {

    private final BusinessRoleService businessRoleService;

    public BusinessRoleController(BusinessRoleService businessRoleService) {
        this.businessRoleService = businessRoleService;
    }

    @GetMapping
    public List<BusinessRoleResponse> findAll() {
        return businessRoleService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BusinessRoleResponse create(@Valid @RequestBody CreateBusinessRoleRequest request) {
        return businessRoleService.create(request);
    }
}
