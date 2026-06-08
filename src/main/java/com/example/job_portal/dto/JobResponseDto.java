package com.example.job_portal.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobResponseDto {

    private Long id;

    private String title;

    private String description;

    private String location;

    private Double salary;
}
