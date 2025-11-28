package com.kranthi.employees.service.impl;

import com.kranthi.employees.dto.EmployeeDto;
import com.kranthi.employees.entity.Employee;
import com.kranthi.employees.mapper.EmployeeMapper;
import com.kranthi.employees.respository.EmployeeRepository;
import com.kranthi.employees.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;


@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    @Override
    public EmployeeDto create(EmployeeDto dto) {

        if(employeeRepository.existsByEmail(dto.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }

        Employee employee = EmployeeMapper.toEmployee(dto);
        Employee savedEmployee = employeeRepository.save(employee);

        return EmployeeMapper.toEmployeeDto(savedEmployee);
    }


    @Override
    public EmployeeDto update(Long id, EmployeeDto dto) {

        Employee employee = employeeRepository.findById(id)
                    .orElseThrow( () -> new NoSuchElementException("Employee not found") );

        if(!employee.getEmail().equals(dto.getEmail()) && employeeRepository.existsByEmail(dto.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }

            employee.setFirstName(dto.getFirstName());
            employee.setLastName(dto.getLastName());
            employee.setEmail(dto.getEmail());
            employee.setSalary(dto.getSalary());
            employee.setDepartment(dto.getDepartment());
            employee.setDateOfJoining(dto.getDateOfJoining());

        Employee updatedEmployee = employeeRepository.save(employee);

        return EmployeeMapper.toEmployeeDto(updatedEmployee);
    }


    @Override
    @Transactional(readOnly = true)
    public EmployeeDto getById(Long id) {
        return employeeRepository.findById(id)
                .map(EmployeeMapper::toEmployeeDto)
                .orElseThrow( () -> new NoSuchElementException("Employee not found") );
    }

    @Override
    public void delete(Long id) {

        if(!employeeRepository.existsById(id)) throw new NoSuchElementException("Employee not found");

        employeeRepository.deleteById(id);

    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeDto> list(Pageable pageable, String search) {

        Page<Employee> page;

        if( search == null || search.isBlank() ){
            page = employeeRepository.findAll(pageable);
        }else{
            page = employeeRepository.findAll(pageable);

            page = new PageImpl<>(
                    page.getContent().stream()
                            .filter(e -> e.getFirstName().toLowerCase().contains(search.toLowerCase())
                                    || e.getLastName().toLowerCase().contains(search.toLowerCase())
                                    || e.getEmail().toLowerCase().contains(search.toLowerCase())
                                    || e.getDepartment().toLowerCase().contains(search.toLowerCase())

                            ).toList(),
                            pageable,
                            page.getTotalElements()
            );
        }

        return page.map(EmployeeMapper::toEmployeeDto);

    }
}
