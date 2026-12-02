package com.example.evaluacion.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record EmployeePatchRequest(
        @Size(min = 1, max = 100, message = "El nombre debe tener entre 1 y 100 caracteres")
        String firstName,

        @Size(max = 100, message = "El segundo nombre no puede exceder 100 caracteres")
        String middleName,

        @Size(min = 1, max = 100, message = "El apellido paterno debe tener entre 1 y 100 caracteres")
        String paternalSurname,

        @Size(max = 100, message = "El apellido materno no puede exceder 100 caracteres")
        String maternalSurname,

        @Min(value = 18, message = "La edad mínima es 18")
        @Max(value = 100, message = "La edad máxima es 100")
        Integer age,

        @Size(min = 1, max = 30, message = "El género debe tener entre 1 y 30 caracteres")
        String gender,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
        LocalDate birthDate,

        @Size(min = 1, max = 120, message = "El puesto debe tener entre 1 y 120 caracteres")
        String jobTitle,

        Boolean active
) {}