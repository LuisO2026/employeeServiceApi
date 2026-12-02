package com.example.evaluacion.mapper;

import com.example.evaluacion.dto.EmployeeCreateRequest;
import com.example.evaluacion.dto.EmployeeResponse;
import com.example.evaluacion.dto.EmployeeUpdateRequest;
import com.example.evaluacion.entity.Employee;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeCreateRequest request) {
        Employee employee = new Employee();
        employee.setFirstName(request.firstName().trim());
        employee.setMiddleName(trimOrNull(request.middleName()));
        employee.setPaternalSurname(request.paternalSurname().trim());
        employee.setMaternalSurname(trimOrNull(request.maternalSurname()));
        employee.setAge(request.age());
        employee.setGender(request.gender().trim());
        employee.setBirthDate(request.birthDate());
        employee.setJobTitle(request.jobTitle().trim());
        employee.setActive(Optional.ofNullable(request.active()).orElse(Boolean.TRUE));
        return employee;
    }

    public void updateEntity(Employee target, EmployeeUpdateRequest request) {
        Optional.ofNullable(request.firstName())
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .ifPresent(target::setFirstName);

        Optional.ofNullable(request.middleName())
                .map(this::trimOrNull)
                .ifPresent(target::setMiddleName);

        Optional.ofNullable(request.paternalSurname())
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .ifPresent(target::setPaternalSurname);

        Optional.ofNullable(request.maternalSurname())
                .map(this::trimOrNull)
                .ifPresent(target::setMaternalSurname);

        Optional.ofNullable(request.age()).ifPresent(target::setAge);

        Optional.ofNullable(request.gender())
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .ifPresent(target::setGender);

        Optional.ofNullable(request.birthDate()).ifPresent(target::setBirthDate);

        Optional.ofNullable(request.jobTitle())
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .ifPresent(target::setJobTitle);

        Optional.ofNullable(request.active()).ifPresent(target::setActive);
    }

    public EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getMiddleName(),
                employee.getPaternalSurname(),
                employee.getMaternalSurname(),
                employee.getAge(),
                employee.getGender(),
                employee.getBirthDate(),
                employee.getJobTitle(),
                employee.getCreatedAt(),
                employee.getActive()
        );
    }

    private String trimOrNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}