package com.support.desk.dto;

import com.support.desk.enitity.TicketComment;
import com.support.desk.enitity.TicketPriority;
import com.support.desk.enitity.TicketStatus;
import com.support.desk.enitity.User;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class TicketEmpDTO {
    private Long ticketId;
    private String title;
    private String description;
    private TicketPriority priority;
    private TicketStatus status;
    private String department;
    private Long customerId;
    private User assignedAgent;
    private LocalDateTime creationTime;
    private LocalDateTime resolutionTime;
    private List<TicketComment> comments;
}
