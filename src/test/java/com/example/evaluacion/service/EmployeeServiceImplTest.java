package com.example.evaluacion.service;

import com.example.evaluacion.dto.EmployeeCreateRequest;
import com.example.evaluacion.dto.EmployeeResponse;
import com.example.evaluacion.dto.EmployeeUpdateRequest;
import com.example.evaluacion.entity.Employee;
import com.example.evaluacion.exception.EmployeeNotFoundException;
import com.example.evaluacion.exception.InvalidRequestException;
import com.example.evaluacion.mapper.EmployeeMapper;
import com.example.evaluacion.repository.EmployeeRepository;
import com.example.evaluacion.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Spy
    private EmployeeMapper employeeMapper = new EmployeeMapper();

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void shouldCreateEmployeesInBatch() {
        EmployeeCreateRequest req = new EmployeeCreateRequest(
                "Ana", "María", "López", "Pérez",
                29, "Femenino", LocalDate.of(1997, 5, 14),
                "Backend Engineer", true
        );

        Employee savedEntity = new Employee();
        savedEntity.setId(1L);
        savedEntity.setFirstName("Ana");
        savedEntity.setMiddleName("María");
        savedEntity.setPaternalSurname("López");
        savedEntity.setMaternalSurname("Pérez");
        savedEntity.setAge(29);
        savedEntity.setGender("Femenino");
        savedEntity.setBirthDate(LocalDate.of(1997, 5, 14));
        savedEntity.setJobTitle("Backend Engineer");
        savedEntity.setCreatedAt(Instant.now());
        savedEntity.setActive(true);

        when(employeeRepository.saveAll(anyList())).thenReturn(List.of(savedEntity));

        List<EmployeeResponse> result = employeeService.createEmployees(List.of(req));

        assertEquals(1, result.size());
        assertEquals("Ana", result.get(0).firstName());
        assertEquals(1L, result.get(0).id());
        verify(employeeRepository).saveAll(anyList());
    }

    @Test
    void shouldThrowWhenBatchIsEmpty() {
        assertThrows(InvalidRequestException.class, () -> employeeService.createEmployees(List.of()));
    }

    @Test
    void shouldUpdateEmployeeFields() {
        Employee existing = new Employee();
        existing.setId(1L);
        existing.setFirstName("Carlos");
        existing.setPaternalSurname("Ruiz");
        existing.setAge(32);
        existing.setGender("Masculino");
        existing.setBirthDate(LocalDate.of(1994, 2, 10));
        existing.setJobTitle("Developer");
        existing.setActive(true);

        EmployeeUpdateRequest updateReq = new EmployeeUpdateRequest(
                null, null, null, null,
                null, null, null,
                "Senior Developer", false
        );

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(employeeRepository.save(existing)).thenReturn(existing);

        EmployeeResponse updated = employeeService.updateEmployee(1L, updateReq);

        assertEquals("Carlos", updated.firstName());
        assertEquals("Senior Developer", updated.jobTitle());
        assertEquals(false, updated.active());
        verify(employeeRepository).save(existing);
    }

    @Test
    void shouldThrowWhenEmployeeNotFound() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.findById(99L));
    }
}