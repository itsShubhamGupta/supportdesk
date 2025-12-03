package com.support.desk.service;


import com.support.desk.dto.TicketDetailsUpdateDTO;
import com.support.desk.dto.TicketEmpDTO;
import com.support.desk.dto.UserRegistrationDTO;
import com.support.desk.enitity.*;
import com.support.desk.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {

    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final TicketCommentRepository ticketCommentRepository;

    public EmployeeService(UserRepository userRepository,
                           TicketRepository ticketRepository,
                           TicketCommentRepository ticketCommentRepository) {

        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
        this.ticketCommentRepository = ticketCommentRepository;
    }

    // Register employee
    public String registerEmployee(UserRegistrationDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setGender(dto.getGender());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setAge(dto.getAge());

        userRepository.save(user);
        return "Employee registered successfully!";
    }

    // Get tickets assigned to employee
    public List<TicketEmpDTO> getAssignedTickets(Long userId) {
        List<Ticket> tickets = ticketRepository.findByAssignedAgent_Id(userId);

        return tickets.stream().map(this::convertToEmpDTO).collect(Collectors.toList());
    }

    // Update ticket (status, priority, comments)
    public String updateTicket(TicketDetailsUpdateDTO dto) {

        Ticket ticket = ticketRepository.findById(dto.getTicketId())
                .orElseThrow(() -> new RuntimeException("Ticket not found!"));

        // Update priority & status
        if (dto.getPriority() != null) {
            ticket.setPriority(dto.getPriority());
        }

        if (dto.getStatus() != null) {
            ticket.setStatus(dto.getStatus());
        }

        // Add comment if exists
        if (dto.getContent() != null && !dto.getContent().isEmpty()) {

            TicketComment comment = new TicketComment();
            comment.setContent(dto.getContent());
            comment.setTicket(ticket);
            comment.setCreatedDate(LocalDateTime.now());

            ticket.getComments().add(comment);
        }

        ticketRepository.save(ticket);
        return "Ticket updated";
    }

    // Conversion method
    private TicketEmpDTO convertToEmpDTO(Ticket ticket) {
        TicketEmpDTO dto = new TicketEmpDTO();

        dto.setTicketId(ticket.getTicketId());
        dto.setTitle(ticket.getTitle());
        dto.setDescription(ticket.getDescription());
        dto.setPriority(ticket.getPriority());
        dto.setStatus(ticket.getStatus());
        dto.setDepartment(ticket.getDepartment());
        dto.setCustomerId(ticket.getCustomer().getId());
        dto.setAssignedAgent(ticket.getAssignedAgent());
        dto.setCreationTime(ticket.getCreationTime());
        dto.setResolutionTime(ticket.getResolutionTime());
        dto.setComments(ticket.getComments());

        return dto;
    }
}

