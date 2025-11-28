package com.kranthi.employees.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmployeeDto {

        private Long id;

        @NotBlank(message = "firstName is required")
        private String firstName;

        @NotBlank(message = "lastName is required")
        private String lastName;

        @Email(message = "email should be valid")
        @NotBlank(message = "lastName is required")
        private String email;

        private Double salary;

        private String department;

        private LocalDate dateOfJoining;

}
