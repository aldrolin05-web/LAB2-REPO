package com.example.lab2ejercicios.repository;
import com.example.lab2ejercicios.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByLastName(String lastName);
    List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
    List<Employee> findBySalaryGreaterThan(BigDecimal salary);
    List<Employee> findBySalaryBetween(BigDecimal min, BigDecimal max);
    List<Employee> findAllByOrderByLastNameAsc();
}
