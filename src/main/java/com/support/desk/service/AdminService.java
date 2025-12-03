package com.support.desk.service;


import com.support.desk.dto.*;
import com.support.desk.enitity.*;
import com.support.desk.repository.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdminService {

    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;

    public AdminService(UserRepository userRepository, TicketRepository ticketRepository) {
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
    }

    // Register Admin
    public String registerAdmin(UserRegistrationDTO dto) {
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        String encodedPassword = bCryptPasswordEncoder.encode(dto.getPassword());

        User admin = new User();
        admin.setUsername(dto.getUsername());
        admin.setFullName(dto.getFullName());
        admin.setEmail(dto.getEmail());
        admin.setPassword(encodedPassword);
        admin.setGender(dto.getGender());
        admin.setPhoneNumber(dto.getPhoneNumber());
        admin.setAge(dto.getAge());

        userRepository.save(admin);
        return "Admin registered successfully!";
    }

    // Get all open tickets
    public List<TicketDTO> getAllOpenTickets() {

        List<Ticket> tickets = ticketRepository.findByStatus(TicketStatus.OPEN);

        return tickets.stream().map(this::convertToTicketDTO).collect(Collectors.toList());
    }

    // Get tickets by status
    public List<TicketDTO> getTicketsByStatus(TicketStatus status) {
        return ticketRepository.findByStatus(status)
                .stream().map(this::convertToTicketDTO)
                .collect(Collectors.toList());
    }

    // Get tickets by department
    public List<TicketDTO> getTicketsByDepartment(String dept) {
        return ticketRepository.findByDepartmentIgnoreCase(dept)
                .stream().map(this::convertToTicketDTO)
                .collect(Collectors.toList());
    }

    // Get tickets assigned to agent
    public List<TicketEmpDTO> getTicketsByAgent(Long agentId) {

        return ticketRepository.findByAssignedAgent_Id(agentId)
                .stream().map(this::convertToEmpDTO)
                .collect(Collectors.toList());
    }

    // Count active tickets (OPEN or IN_PROGRESS)
    public Long getActiveTicketCount() {
        return ticketRepository.countByStatus(TicketStatus.OPEN)
                + ticketRepository.countByStatus(TicketStatus.IN_PROGRESS);
    }

    // Assign ticket to employee
    public TicketDTO assignTicket(Long ticketId, Long agentId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found!"));

        User agent = userRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found!"));

        ticket.setAssignedAgent(agent);
        ticket.setStatus(TicketStatus.IN_PROGRESS);

        ticketRepository.save(ticket);

        return convertToTicketDTO(ticket);
    }

    // Convert Ticket -> TicketDTO
    private TicketDTO convertToTicketDTO(Ticket t) {

        TicketDTO dto = new TicketDTO();

        dto.setTicketId(t.getTicketId());
        dto.setTitle(t.getTitle());
        dto.setDescription(t.getDescription());
        dto.setStatus(t.getStatus());
        dto.setPriority(t.getPriority());
        dto.setDepartment(t.getDepartment());
        dto.setCreationTime(t.getCreationTime());
        dto.setResolutionTime(t.getResolutionTime());

        return dto;
    }

    // Convert Ticket → TicketEmpDTO
    private TicketEmpDTO convertToEmpDTO(Ticket t) {

        TicketEmpDTO dto = new TicketEmpDTO();

        dto.setTicketId(t.getTicketId());
        dto.setTitle(t.getTitle());
        dto.setDescription(t.getDescription());
        dto.setPriority(t.getPriority());
        dto.setStatus(t.getStatus());
        dto.setDepartment(t.getDepartment());
        dto.setCustomerId(t.getCustomer().getId());
        dto.setAssignedAgent(t.getAssignedAgent());
        dto.setCreationTime(t.getCreationTime());
        dto.setResolutionTime(t.getResolutionTime());
        dto.setComments(t.getComments());

        return dto;
    }
}

