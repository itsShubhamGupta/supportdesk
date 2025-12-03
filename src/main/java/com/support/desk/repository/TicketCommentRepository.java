package com.support.desk.repository;

import com.support.desk.enitity.TicketComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketCommentRepository extends JpaRepository<TicketComment,Long> {
    List<TicketComment> findByTicketId(Long ticketId);

}
