package com.velocity.oms.controller;
import com.velocity.oms.dto.ApiDtos.DashboardResponse;import com.velocity.oms.service.DashboardService;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/dashboard")
public class DashboardController {private final DashboardService service;public DashboardController(DashboardService s){service=s;}@GetMapping("/summary")public DashboardResponse summary(){return service.summary();}}
