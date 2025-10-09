package com.example.mapping.controller;

import org.springframework.web.bind.annotation.*;

import com.example.mapping.service.TrackerService;

import java.util.*;

@RestController
@RequestMapping("/api/tracker")
//@CrossOrigin(origins = "http://localhost:4200") 
public class TrackerController {
    private final TrackerService service;
    
    public TrackerController(TrackerService service) { 
        this.service = service; 
    }

    @GetMapping("/student/{id}/cumulative")
    public Map<String,Object> getCumulativeSummary(@PathVariable Integer id) {
        return service.getCumulativeSummary(id);
    }

    @GetMapping("/student/{id}/semester/{sem}") 
    public Map<String,Object> getSemesterSummary(@PathVariable Integer id, @PathVariable String sem) {
        return service.getSemesterSummary(id, sem);
    }
}