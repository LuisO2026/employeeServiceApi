package com.example.evaluacion.repository;

import com.example.evaluacion.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
            SELECT e FROM Employee e
            WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%'))
               OR LOWER(COALESCE(e.middleName, '')) LIKE LOWER(CONCAT('%', :name, '%'))
               OR LOWER(e.paternalSurname) LIKE LOWER(CONCAT('%', :name, '%'))
               OR LOWER(COALESCE(e.maternalSurname, '')) LIKE LOWER(CONCAT('%', :name, '%'))
            """)
    List<Employee> searchByPartialName(@Param("name") String name);
}