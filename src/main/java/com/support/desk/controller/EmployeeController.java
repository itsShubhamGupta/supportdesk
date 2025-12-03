package com.support.desk.controller;

import com.support.desk.dto.TicketDetailsUpdateDTO;
import com.support.desk.dto.TicketEmpDTO;
import com.support.desk.dto.UserRegistrationDTO;
import com.support.desk.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Register employee
    @PostMapping("/register/employee")
    public ResponseEntity<String> registerEmployee(
            @Valid @RequestBody UserRegistrationDTO registrationDto) {

        String response = employeeService.registerEmployee(registrationDto);

        return ResponseEntity.ok(response);
    }

    // Get all assigned tickets
    @GetMapping("/tickets/{userId}")
    public ResponseEntity<List<TicketEmpDTO>> getAssignedTickets(
            @PathVariable Long userId) {

        return ResponseEntity.ok(employeeService.getAssignedTickets(userId));
    }

    // Update ticket by employee
    @PutMapping("/ticket/update")
    public ResponseEntity<String> updateTicket(
            @RequestBody TicketDetailsUpdateDTO ticketDetailsUpdateDTO) {

        return ResponseEntity.ok(employeeService.updateTicket(ticketDetailsUpdateDTO));
    }
}

