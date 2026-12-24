package com.gattik.project.repository;

import com.gattik.project.dto.UserResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TicketRepository extends JpaRepository<UserResponse, UUID> {
}
