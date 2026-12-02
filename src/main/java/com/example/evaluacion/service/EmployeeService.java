package com.example.evaluacion.service;

import com.example.evaluacion.dto.EmployeeCreateRequest;
import com.example.evaluacion.dto.EmployeeResponse;
import com.example.evaluacion.dto.EmployeeUpdateRequest;
import com.example.evaluacion.dto.EmployeePatchRequest;

import java.util.List;

public interface EmployeeService {

    List<EmployeeResponse> findAll();

    EmployeeResponse findById(Long id);

    List<EmployeeResponse> createEmployees(List<EmployeeCreateRequest> requests);

    EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request);

    EmployeeResponse patchEmployee(Long id, EmployeePatchRequest request);

    void deleteById(Long id);

    List<EmployeeResponse> searchByName(String name);
}