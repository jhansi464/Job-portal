package com.example.job_portal.service;



import com.example.job_portal.dto.ApplicationRequestDto;
import com.example.job_portal.dto.ApplicationResponseDto;
import com.example.job_portal.entity.Application;
import com.example.job_portal.repository.ApplicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public ApplicationResponseDto applyForJob(
            ApplicationRequestDto dto){

        Optional<Application> existingApplication =
                applicationRepository.findByUserIdAndJobId(
                        dto.getUserId(),
                        dto.getJobId()
                );

        if(existingApplication.isPresent()){
            throw new IllegalArgumentException(
                    "User already applied for this job"
            );
        }

        Application application = new Application();

        application.setUserId(dto.getUserId());
        application.setJobId(dto.getJobId());
        application.setStatus("APPLIED");
        application.setAppliedDate(LocalDate.now());

        Application saved =
                applicationRepository.save(application);

        return new ApplicationResponseDto(
                saved.getId(),
                saved.getUserId(),
                saved.getJobId(),
                saved.getStatus(),
                saved.getAppliedDate()
        );
    }
    public List<ApplicationResponseDto> getApplicationsByUserId(
            Long userId){

        List<Application> applications =
                applicationRepository.findByUserId(userId);

        return applications.stream()
                .map(app -> new ApplicationResponseDto(
                        app.getId(),
                        app.getUserId(),
                        app.getJobId(),
                        app.getStatus(),
                        app.getAppliedDate()
                ))
                .toList();
    }
    public List<ApplicationResponseDto> getApplicationsByJobId(
            Long jobId){

        List<Application> applications =
                applicationRepository.findByJobId(jobId);

        return applications.stream()
                .map(app -> new ApplicationResponseDto(
                        app.getId(),
                        app.getUserId(),
                        app.getJobId(),
                        app.getStatus(),
                        app.getAppliedDate()
                ))
                .toList();
    }
}
