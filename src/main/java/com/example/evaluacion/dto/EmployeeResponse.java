package com.example.evaluacion.dto;

import com.example.evaluacion.constants.EmployeeConstants;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.Instant;
import java.time.LocalDate;

public record EmployeeResponse(
        Long id,
        String firstName,
        String middleName,
        String paternalSurname,
        String maternalSurname,
        Integer age,
        String gender,
        @JsonFormat(pattern = EmployeeConstants.BIRTH_DATE_PATTERN)
        LocalDate birthDate,
        String jobTitle,
        Instant createdAt,
        Boolean active
) {}