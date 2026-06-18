package com.rajuProject.springProject.project.controller;
//Operations
//GET :-/employees
//POST :-/employees
//DELETE : /employees

import com.rajuProject.springProject.project.dtos.EmployeeDto;
import jakarta.websocket.server.PathParam;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.Month;
import java.util.Date;

@RestController
public class EmployeeController {
    @GetMapping(path="/employee/{id}")
    public EmployeeDto getEmployees(@PathVariable("id") Long id){
        return new EmployeeDto(id,"raju",true, LocalDate.now());
    }
    @GetMapping(path="/employee")
    public EmployeeDto getEmployeesByPath(@PathParam("id") Long id){
        return new EmployeeDto(id,"raju",true, LocalDate.now());
    }
}
