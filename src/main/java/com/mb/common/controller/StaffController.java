

package com.mb.common.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mb.common.service.StaffService;

import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/api/staff")
@RequiredArgsConstructor


public class StaffController {
    private final StaffService staffService;
    // getAll, getById, create, deactivate
}