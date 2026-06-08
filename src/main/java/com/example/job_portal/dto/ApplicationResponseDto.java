package com.example.job_portal.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponseDto {

    private Long id;

    private Long userId;

    private Long jobId;

    private String status;

    private LocalDate appliedDate;
}
