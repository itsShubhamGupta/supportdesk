package com.support.desk.dto;


import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class TicketCommentDTO {

    @Size(max = 1000, message = "Comment content must not exceed 1000 characters")
    private String content;
    private LocalDateTime createdAt;
}
