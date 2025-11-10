package org.example.eventsystemvalid.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event
{
    @NotNull(message = "ID must not be null")
    @Min(value = 100, message = "ID must be 100 or more")
    private int id;
    @NotEmpty(message = "Name must not be empty")
    @Size(min = 16, message = "Name must be at least 16 characters long")
    private String description;
    @NotNull(message = "Capacity must not be null")
    @Min(value = 26, message = "Capacity must be 26 or more length")
    private int capacity;

    private LocalDateTime startDate;
    @Future(message = "you can't make an event in the past")
    private LocalDateTime endDate;
}
