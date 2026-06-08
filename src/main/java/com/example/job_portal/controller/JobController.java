package com.example.job_portal.controller;

import com.example.job_portal.dto.JobRequestDto;
import com.example.job_portal.dto.JobResponseDto;
import com.example.job_portal.service.JobService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public JobResponseDto createJob(
            @Valid @RequestBody JobRequestDto dto){

        return jobService.createJob(dto);
    }
    @GetMapping
    public List<JobResponseDto> getAllJobs(){
        return jobService.getAllJobs();
    }
    @GetMapping("/{id}")
    public JobResponseDto getJobById(
            @PathVariable Long id){

        return jobService.getJobById(id);
    }
    @PutMapping("/{id}")
    public JobResponseDto updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequestDto dto){

        return jobService.updateJob(id,dto);
    }
    @DeleteMapping("/{id}")
    public String deleteJob(
            @PathVariable Long id){

        jobService.deleteJob(id);

        return "Job deleted successfully";
    }
    @GetMapping("/search")
    public List<JobResponseDto> searchJobs(
            @RequestParam String keyword){

        return jobService.searchJobs(keyword);
    }
    @GetMapping("/paged")
    public Page<JobResponseDto> getJobs(

            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy){

        return jobService.getJobs(
                page,
                size,
                sortBy
        );
    }
    @GetMapping("/sorted")
    public List<JobResponseDto> getJobsSorted(){

        return jobService.getJobsSorted();
    }
}
