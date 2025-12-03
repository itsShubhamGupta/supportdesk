package com.support.desk.controller;


import com.support.desk.dto.*;
import com.support.desk.enitity.TicketStatus;
import com.support.desk.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // 1. Register admin
    @PostMapping("/register/admin")
    public ResponseEntity<?> registerAdmin(
            @Valid @RequestBody UserRegistrationDTO registrationDto) {

        return ResponseEntity.ok(adminService.registerAdmin(registrationDto));
    }

    // 2. Get all open tickets
    @GetMapping("/tickets")
    public ResponseEntity<List<TicketDTO>> getAllOpenTickets() {
        return ResponseEntity.ok(adminService.getAllOpenTickets());
    }

    // 3. Get tickets by status
    @GetMapping("/tickets/status/{status}")
    public ResponseEntity<List<TicketDTO>> getTicketsByStatus(@PathVariable String status) {

        TicketStatus ticketStatus = TicketStatus.valueOf(status.toUpperCase());

        return ResponseEntity.ok(adminService.getTicketsByStatus(ticketStatus));
    }

    // 4. Get tickets by department
    @GetMapping("/tickets/department/{department}")
    public ResponseEntity<List<TicketDTO>> getTicketsByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(adminService.getTicketsByDepartment(department));
    }

    // 5. Get tickets assigned to agent
    @GetMapping("/tickets/agent/{userId}")
    public ResponseEntity<List<TicketEmpDTO>> getTicketsByAgent(
            @PathVariable Long userId) {

        return ResponseEntity.ok(adminService.getTicketsByAgent(userId));
    }

    // 6. Count active tickets
    @GetMapping("/tickets/count")
    public Long getTotalActiveTickets() {
        return adminService.getActiveTicketCount();
    }

    // 7. Assign ticket to employee
    @PutMapping("/ticket/assign")
    public ResponseEntity<TicketDTO> assignTicket(
            @RequestParam Long ticketId,
            @RequestParam Long userId) {

        return ResponseEntity.ok(adminService.assignTicket(ticketId, userId));
    }
}

