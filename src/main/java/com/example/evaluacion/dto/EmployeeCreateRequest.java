package com.example.evaluacion.dto;

import com.example.evaluacion.constants.EmployeeConstants;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record EmployeeCreateRequest(
        @NotBlank(message = "El primer nombre es obligatorio")
        @Size(max = 80)
        String firstName,

        @Size(max = 80)
        String middleName,

        @NotBlank(message = "El apellido paterno es obligatorio")
        @Size(max = 80)
        String paternalSurname,

        @Size(max = 80)
        String maternalSurname,

        @NotNull(message = "La edad es obligatoria")
        @Min(value = EmployeeConstants.MIN_AGE, message = "La edad mínima es 18")
        @Max(value = EmployeeConstants.MAX_AGE, message = "La edad máxima es 100")
        Integer age,

        @NotBlank(message = "El sexo es obligatorio")
        @Size(max = 20)
        String gender,

        @NotNull(message = "La fecha de nacimiento es obligatoria")
        @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
        @JsonFormat(pattern = EmployeeConstants.BIRTH_DATE_PATTERN)
        LocalDate birthDate,

        @NotBlank(message = "El puesto es obligatorio")
        @Size(max = 100)
        String jobTitle,

        Boolean active
) {}