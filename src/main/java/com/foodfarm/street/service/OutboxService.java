package com.foodfarm.street.service;

import java.time.Instant;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.foodfarm.street.entity.OutboxEvent;
import com.foodfarm.street.repository.OutboxRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class OutboxService {
    
    private final OutboxRepository outboxRepository;
    private final ModelMapper modelMapper = new ModelMapper();

    public void saveEvent(
        String aggregateType,
        String aggregateId,
        String eventType,
        Object payload
    ){
        try {
            OutboxEvent outboxEvent = new OutboxEvent();
            outboxEvent.setAggregateId(aggregateId);
            outboxEvent.setId(UUID.randomUUID());
            outboxEvent.setType(eventType);
            outboxEvent.setAggregateType(aggregateType);
            outboxEvent.setPayload(payload.toString());
            outboxEvent.setCreatedAt(Instant.now());
            outboxRepository.save(outboxEvent);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to serialize outbox event", e
            );        }
    }

}
