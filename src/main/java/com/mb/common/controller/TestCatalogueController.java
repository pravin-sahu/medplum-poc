
package com.mb.common.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mb.common.service.TestCatalogueService;

import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/api/catalogue")
@RequiredArgsConstructor
public class TestCatalogueController {
    private final TestCatalogueService testCatalogueService;
    // getAll, getById, create, update, deactivate
}