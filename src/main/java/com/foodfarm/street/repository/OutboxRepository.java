package com.foodfarm.street.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodfarm.street.entity.OutboxEvent;

import java.util.UUID;

public interface OutboxRepository
        extends JpaRepository<OutboxEvent, UUID> {
}