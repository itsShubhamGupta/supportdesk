package com.support.desk.dto;

import com.support.desk.enitity.TicketComment;
import com.support.desk.enitity.TicketPriority;
import com.support.desk.enitity.TicketStatus;
import com.support.desk.enitity.User;
import lombok.Data;


import java.time.LocalDateTime;
import java.util.List;

@Data
public class TicketDTO {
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

    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TicketPriority getPriority() {
        return priority;
    }

    public void setPriority(TicketPriority priority) {
        this.priority = priority;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public User getAssignedAgentId() {
        return assignedAgent;
    }

    public void setAssignedAgentId(User assignedAgent) {
        this.assignedAgent = assignedAgent;
    }
}
