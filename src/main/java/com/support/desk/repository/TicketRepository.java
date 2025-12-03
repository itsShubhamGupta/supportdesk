package com.support.desk.repository;

import com.support.desk.enitity.Ticket;
import com.support.desk.enitity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface TicketRepository extends JpaRepository<Ticket,Long> {
    List<Ticket> findByCustomerId(Long customerId);
    List<Ticket> findByStatus(TicketStatus status);

    List<Ticket> findByDepartmentIgnoreCase(String department);

    List<Ticket> findByAssignedAgent_Id(Long agentId);

    Long countByStatus(TicketStatus status);


}
