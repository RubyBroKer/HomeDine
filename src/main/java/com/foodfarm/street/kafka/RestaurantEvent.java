package com.foodfarm.street.kafka;

import java.time.Instant;

import lombok.Data;

public record RestaurantEvent(

        Long restaurantId,
        String restaurantName,
        String address,
        String phoneNumber

) {}
