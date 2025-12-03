package com.support.desk.controller;

import com.support.desk.dto.TicketCommentDTO;
import com.support.desk.dto.TicketDTO;
import com.support.desk.dto.UserRegistrationDTO;
import com.support.desk.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    UserService userService;

    @PostMapping("/register/customer")
    public ResponseEntity<String> registerCustomer(
            @Valid @RequestBody UserRegistrationDTO registrationDto) {
        return new ResponseEntity<>(userService.registerUser(registrationDto), HttpStatus.OK);
    }

    @PostMapping("/raise/issue")
    public ResponseEntity<TicketDTO> generateIssue(
            @Valid @RequestBody TicketDTO ticketDTO,
            @RequestParam Long userId) {
        TicketDTO createdTicket = userService.raiseTicket(ticketDTO, userId);
        return ResponseEntity.status(201).body(createdTicket);
    }
//    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/tickets/{userId}")
    public ResponseEntity<List<TicketDTO>> getMyTickets(
            @PathVariable Long userId) {
        return new ResponseEntity<>(userService.getTicketsForCustomer(userId), HttpStatus.OK);
    }

    @GetMapping("/comments/{ticketId}")
    public ResponseEntity<List<TicketCommentDTO>> getComments(
            @PathVariable Long ticketId) {
        return new ResponseEntity<>(userService.getCommentsForTicket(ticketId), HttpStatus.OK);
    }
}

