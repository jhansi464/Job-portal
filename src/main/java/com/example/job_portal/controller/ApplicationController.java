package com.example.job_portal.controller;

import com.example.job_portal.dto.ApplicationRequestDto;
import com.example.job_portal.dto.ApplicationResponseDto;
import com.example.job_portal.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping
    public ApplicationResponseDto applyForJob(
            @RequestBody ApplicationRequestDto dto){

        return applicationService.applyForJob(dto);
    }
    @GetMapping("/user/{userId}")
    public List<ApplicationResponseDto>
    getApplicationsByUserId(
            @PathVariable Long userId){

        return applicationService
                .getApplicationsByUserId(userId);
    }
    @GetMapping("/job/{jobId}")
    public List<ApplicationResponseDto>
    getApplicationsByJobId(
            @PathVariable Long jobId){

        return applicationService
                .getApplicationsByJobId(jobId);
    }
}
