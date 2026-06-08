package com.example.job_portal.service;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.example.job_portal.dto.JobRequestDto;
import com.example.job_portal.dto.JobResponseDto;
import com.example.job_portal.entity.Job;
import com.example.job_portal.exception.JobNotFoundException;
import com.example.job_portal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public JobResponseDto createJob(JobRequestDto dto){

        Job job = new Job();

        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());

        Job savedJob = jobRepository.save(job);

        return new JobResponseDto(
                savedJob.getId(),
                savedJob.getTitle(),
                savedJob.getDescription(),
                savedJob.getLocation(),
                savedJob.getSalary()
        );
    }
    public List<JobResponseDto> getAllJobs(){

        List<Job> jobs = jobRepository.findAll();

        return jobs.stream()
                .map(job -> new JobResponseDto(
                        job.getId(),
                        job.getTitle(),
                        job.getDescription(),
                        job.getLocation(),
                        job.getSalary()
                ))
                .toList();
    }
    public JobResponseDto getJobById(Long id){

        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException(
                                "Job not found with id: " + id
                        )
                );

        return new JobResponseDto(
                job.getId(),
                job.getTitle(),
                job.getDescription(),
                job.getLocation(),
                job.getSalary()
        );
    }
    public JobResponseDto updateJob(Long id, JobRequestDto dto){

        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException(
                                "Job not found with id: " + id
                        )
                );

        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());

        Job updatedJob = jobRepository.save(job);

        return new JobResponseDto(
                updatedJob.getId(),
                updatedJob.getTitle(),
                updatedJob.getDescription(),
                updatedJob.getLocation(),
                updatedJob.getSalary()
        );
    }
    public void deleteJob(Long id){

        if(!jobRepository.existsById(id)){
            throw new JobNotFoundException(
                    "Job not found with id: " + id
            );
        }

        jobRepository.deleteById(id);
    }
    public List<JobResponseDto> searchJobs(String keyword){

        List<Job> jobs =
                jobRepository.findByTitleContainingIgnoreCase(keyword);

        return jobs.stream()
                .map(job -> new JobResponseDto(
                        job.getId(),
                        job.getTitle(),
                        job.getDescription(),
                        job.getLocation(),
                        job.getSalary()
                ))
                .toList();
    }
    public Page<JobResponseDto> getJobs(
            int page,
            int size){

        Pageable pageable =
                PageRequest.of(page,size);

        Page<Job> jobs =
                jobRepository.findAll(pageable);

        return jobs.map(job ->
                new JobResponseDto(
                        job.getId(),
                        job.getTitle(),
                        job.getDescription(),
                        job.getLocation(),
                        job.getSalary()
                )
        );
    }
    public List<JobResponseDto> getJobsSorted(){

        List<Job> jobs =
                jobRepository.findAll(
                        Sort.by("salary")
                );

        return jobs.stream()
                .map(job ->
                        new JobResponseDto(
                                job.getId(),
                                job.getTitle(),
                                job.getDescription(),
                                job.getLocation(),
                                job.getSalary()
                        )
                )
                .toList();
    }
    public Page<JobResponseDto> getJobs(
            int page,
            int size,
            String sortBy){

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(sortBy)
                );

        Page<Job> jobs =
                jobRepository.findAll(pageable);

        return jobs.map(job ->
                new JobResponseDto(
                        job.getId(),
                        job.getTitle(),
                        job.getDescription(),
                        job.getLocation(),
                        job.getSalary()
                )
        );
    }
}
