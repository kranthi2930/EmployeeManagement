package com.kranthi.employees.mapper;

import com.kranthi.employees.dto.EmployeeDto;
import com.kranthi.employees.entity.Employee;


/*
* simple manual mapper used here
* But (Alternatively MapStruct can autogenerate mappers)
* */
public class EmployeeMapper {

    private EmployeeMapper(){

    }

    public static EmployeeDto toEmployeeDto(Employee emp){

        if(emp == null) return null;

        return EmployeeDto.builder()
                .id(emp.getId())
                .firstName(emp.getFirstName())
                .lastName(emp.getLastName())
                .email(emp.getEmail())
                .salary(emp.getSalary())
                .department(emp.getDepartment())
                .dateOfJoining(emp.getDateOfJoining())
                .build();
    }


    public static Employee toEmployee(EmployeeDto dto){

        if(dto == null) return null;

        return Employee.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .salary(dto.getSalary())
                .department(dto.getDepartment())
                .dateOfJoining(dto.getDateOfJoining())
                .build();

    }


}
