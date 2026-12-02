package com.example.evaluacion.dto;

import com.example.evaluacion.constants.EmployeeConstants;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record EmployeeUpdateRequest(
        @Size(max = 80)
        String firstName,

        @Size(max = 80)
        String middleName,

        @Size(max = 80)
        String paternalSurname,

        @Size(max = 80)
        String maternalSurname,

        @Min(value = EmployeeConstants.MIN_AGE, message = "La edad mínima es 18")
        @Max(value = EmployeeConstants.MAX_AGE, message = "La edad máxima es 100")
        Integer age,

        @Size(max = 20)
        String gender,

        @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
        @JsonFormat(pattern = EmployeeConstants.BIRTH_DATE_PATTERN)
        LocalDate birthDate,

        @Size(max = 100)
        String jobTitle,

        Boolean active
) {}