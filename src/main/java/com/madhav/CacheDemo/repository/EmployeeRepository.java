package com.madhav.CacheDemo.repository;

import com.madhav.CacheDemo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
