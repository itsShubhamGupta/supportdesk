package com.support.desk.dto;

import com.support.desk.enitity.TicketPriority;
import com.support.desk.enitity.TicketStatus;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TicketDetailsUpdateDTO {
    private Long ticketId;

    @Size(max = 1000)
    private String content;

    private LocalDateTime createdAt;

    private TicketPriority priority;

    private TicketStatus status;
}
