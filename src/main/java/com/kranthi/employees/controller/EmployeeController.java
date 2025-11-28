package com.kranthi.employees.controller;


import com.kranthi.employees.dto.EmployeeDto;
import com.kranthi.employees.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/empmgmtapi/v1/employees")
public class EmployeeController {

        private final EmployeeService employeeService;

        public EmployeeController(EmployeeService employeeService){
            this.employeeService = employeeService;
        }

        @PostMapping
        public ResponseEntity<EmployeeDto> create(@Valid @RequestBody EmployeeDto employeeDto){
            EmployeeDto createdEmployeeDto = employeeService.create(employeeDto);

            return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployeeDto);
        }


        @GetMapping("/{id}")
        public ResponseEntity<EmployeeDto> getById(@PathVariable Long id){

            return ResponseEntity.ok(employeeService.getById(id));
        }

        @PutMapping("/{id}")
        public ResponseEntity<EmployeeDto> update(@PathVariable Long id, @Valid @RequestBody EmployeeDto employeeDto){

            return ResponseEntity.ok(employeeService.update(id, employeeDto));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable Long id){
            employeeService.delete(id);

            return ResponseEntity.noContent().build();
        }

        @GetMapping
        public ResponseEntity<Page<EmployeeDto>> list(
                @RequestParam(defaultValue = "0")    int page,
                @RequestParam(defaultValue = "20")    int size,
                @RequestParam(defaultValue = "id, asc")    String[] sort,
                @RequestParam(required = false)    String search
        ){

            Sort sorting = Sort.by( Sort.Order.by("id") );

            if(sort != null && sort.length == 2){
                sorting = Sort.by( Sort.Direction.fromString( sort[1] ), sort[0] );
            }

            Pageable pageable = PageRequest.of(page, size, sorting);
            Page<EmployeeDto> resultPage = employeeService.list(pageable, search);

            return ResponseEntity.ok(resultPage);
        }

}
