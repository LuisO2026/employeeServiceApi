package com.example.evaluacion.service.impl;

import com.example.evaluacion.constants.EmployeeConstants;
import com.example.evaluacion.dto.EmployeeCreateRequest;
import com.example.evaluacion.dto.EmployeeResponse;
import com.example.evaluacion.dto.EmployeeUpdateRequest;
import com.example.evaluacion.dto.EmployeePatchRequest;
import com.example.evaluacion.entity.Employee;
import com.example.evaluacion.exception.EmployeeNotFoundException;
import com.example.evaluacion.exception.InvalidRequestException;
import com.example.evaluacion.mapper.EmployeeMapper;
import com.example.evaluacion.repository.EmployeeRepository;
import com.example.evaluacion.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public List<EmployeeResponse> findAll() {
        log.debug("Consultando listado completo de empleados");
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse findById(Long id) {
        log.debug("Buscando empleado con id={}", id);
        return employeeRepository.findById(id)
                .map(employeeMapper::toResponse)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        String.format(EmployeeConstants.EMPLOYEE_NOT_FOUND_MSG, id)
                ));
    }

    @Override
    @Transactional
    public List<EmployeeResponse> createEmployees(List<EmployeeCreateRequest> requests) {
        if (requests == null || requests.isEmpty()) {
            throw new InvalidRequestException(EmployeeConstants.EMPTY_BATCH_MSG);
        }

        List<Employee> entities = requests.stream()
                .map(employeeMapper::toEntity)
                .toList();

        List<Employee> saved = employeeRepository.saveAll(entities);
        log.info("Se registraron {} empleado(s)", saved.size());

        return saved.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest request) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        String.format(EmployeeConstants.EMPLOYEE_NOT_FOUND_MSG, id)
                ));

        employeeMapper.updateEntity(existing, request);
        Employee updated = employeeRepository.save(existing);
        log.info("Empleado actualizado con id={}", updated.getId());

        return employeeMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public EmployeeResponse patchEmployee(Long id, EmployeePatchRequest request) {
        Employee existing = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException(
                String.format(EmployeeConstants.EMPLOYEE_NOT_FOUND_MSG, id)
        ));

        if (request.firstName() != null) {
            existing.setFirstName(request.firstName().trim());
        }
        if (request.middleName() != null) {
            existing.setMiddleName(request.middleName().trim());
        }
        if (request.paternalSurname() != null) {
            existing.setPaternalSurname(request.paternalSurname().trim());
        }
        if (request.maternalSurname() != null) {
            existing.setMaternalSurname(request.maternalSurname().trim());
        }
        if (request.age() != null) {
            existing.setAge(request.age());
        }
        if (request.gender() != null) {
            existing.setGender(request.gender().trim());
        }
        if (request.birthDate() != null) {
            existing.setBirthDate(request.birthDate());
        }
        if (request.jobTitle() != null) {
            existing.setJobTitle(request.jobTitle().trim());
        }
        if (request.active() != null) {
            existing.setActive(request.active());
        }

        Employee updated = employeeRepository.save(existing);
        log.info("Empleado actualizado con id={}", updated.getId());

        return employeeMapper.toResponse(updated);
    }



    @Override
    @Transactional
    public void deleteById(Long id) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        String.format(EmployeeConstants.EMPLOYEE_NOT_FOUND_MSG, id)
                ));

        employeeRepository.delete(existing);
        log.info("Empleado eliminado con id={}", id);
    }

    @Override
    public List<EmployeeResponse> searchByName(String name) {
        String normalized = name == null ? "" : name.trim();
        if (normalized.isEmpty()) {
            return findAll();
        }
        log.debug("Buscando empleados por nombre parcial='{}'", normalized);
        return employeeRepository.searchByPartialName(normalized).stream()
                .map(employeeMapper::toResponse)
                .toList();
    }
}