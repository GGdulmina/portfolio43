package com.dulmina.portfolio.repository;

import com.dulmina.portfolio.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

    // Find all messages sorted newest-first for the dashboard
    List<ContactMessage> findAllByOrderByReceivedAtDesc();

    // Count unread messages — used for dashboard badge/counter
    long countByReadFalse();
}
