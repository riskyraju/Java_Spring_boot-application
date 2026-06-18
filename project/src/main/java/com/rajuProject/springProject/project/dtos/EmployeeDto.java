package com.rajuProject.springProject.project.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
//@NoArgsConstructor
public class EmployeeDto {
    private Long id;
    private String name;
    private boolean isActive;
    private LocalDate dateOfJoining;

    public EmployeeDto(long id, String name, boolean isActive, LocalDate dateOfJoining) {
        this.id = id;
        this.name = name;
        this.isActive = isActive;
        this.dateOfJoining = dateOfJoining;
    }

}
