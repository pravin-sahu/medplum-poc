package com.mb.common.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mb.common.service.ResultService;

import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/api/results")
@RequiredArgsConstructor
public class ResultController {
    private final ResultService resultService;
    // submitResults
}