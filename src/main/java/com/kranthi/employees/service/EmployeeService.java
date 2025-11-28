package com.kranthi.employees.service;

import com.kranthi.employees.dto.EmployeeDto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {

        EmployeeDto create(EmployeeDto dto);
        EmployeeDto update(Long id, EmployeeDto dto);
        EmployeeDto getById(Long id);

        void delete(Long id);


        Page<EmployeeDto> list(Pageable pageable, String search);
}
