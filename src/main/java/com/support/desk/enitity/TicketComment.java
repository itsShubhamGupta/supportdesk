package com.support.desk.enitity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
public class TicketComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String content;

    // Many comments belong to one ticket
    @ManyToOne(fetch = FetchType.LAZY)
    private Ticket ticket;

    // Many comments made by one user
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    private LocalDateTime createdDate;

    // Constructors
    public TicketComment() {}

    public TicketComment(Long id, String content, Ticket ticket, User user, LocalDateTime createdDate) {
        this.id = id;
        this.content = content;
        this.ticket = ticket;
        this.user = user;
        this.createdDate = createdDate;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Ticket getTicket() { return ticket; }
    public void setTicket(Ticket ticket) { this.ticket = ticket; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}

