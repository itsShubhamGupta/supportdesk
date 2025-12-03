package com.support.desk.service;

import com.support.desk.dto.TicketCommentDTO;
import com.support.desk.dto.TicketDTO;
import com.support.desk.dto.UserRegistrationDTO;
import com.support.desk.enitity.*;
import com.support.desk.repository.TicketCommentRepository;
import com.support.desk.repository.TicketRepository;
import com.support.desk.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TicketCommentRepository ticketCommentRepository;

    @Autowired
    private TicketRepository ticketRepository;

    // To encrypt user password
//    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String registerUser(UserRegistrationDTO dto) {

        // Check if email already exists
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email is already registered!");
        }

        // Convert DTO → Entity
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());

        // encrypt password before saving
        user.setPassword(dto.getPassword());

        user.setAge(dto.getAge());
        user.setGender(dto.getGender());
        user.setPhoneNumber(dto.getPhoneNumber());

//        if (role.contains("ROLE_EMPLOYEE") || role.contains("ROLE_ADMIN")) {
//            user.setEmployeeCode(registrationDTO.getEmployeeCode());
//            user.setDepartment(registrationDTO.getDepartment());
//        } else {
//            user.setEmployeeCode("NA");
//            user.setDepartment("NA");
//        }
//
//        Set<Role> roles = new HashSet<>();
//        Role updatedRoles = new Role();
//        updatedRoles.setRoleName(role);
//        roles.add(updatedRoles);
//        user.setRoles(roles);
//

        // Save user to DB
        userRepository.save(user);

        return "User registered successfully!";
    }

    public TicketDTO raiseTicket(TicketDTO dto, Long customerId) {

        User customer = userRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Ticket ticket = new Ticket();
        ticket.setTicketId(generateTicketId());
        ticket.setTitle(dto.getTitle());
        ticket.setDescription(dto.getDescription());
        ticket.setDepartment(dto.getDepartment());

        ticket.setPriority(TicketPriority.MEDIUM);
        ticket.setStatus(TicketStatus.OPEN);

        ticket.setCustomer(customer);
        ticket.setCreationTime(LocalDateTime.now());

        ticketRepository.save(ticket);

        return dto;
    }

    private Long generateTicketId() {
        return 100000L + new Random().nextInt(900000);
    }

    public List<TicketDTO> getTicketsForCustomer(Long customerId) {

        List<Ticket> tickets = ticketRepository.findByCustomerId(customerId);

        return tickets.stream()
                .map(t -> {
                    TicketDTO dto = new TicketDTO();
                    dto.setTitle(t.getTitle());
                    dto.setDescription(t.getDescription());
                    dto.setDepartment(t.getDepartment());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public List<TicketCommentDTO> getCommentsForTicket(Long ticketId) {

        List<TicketComment> comments = ticketCommentRepository.findByTicketId(ticketId);

        return comments.stream()
                .map(c -> {
                    TicketCommentDTO dto = new TicketCommentDTO();
                    dto.setContent(c.getContent());
                    dto.setCreatedAt(c.getCreatedDate());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
