package org.example.eventsystemvalid.Controller;

import jakarta.validation.Valid;
import org.example.eventsystemvalid.Api.ApiResponse;
import org.example.eventsystemvalid.Model.Event;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController
{
    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public ResponseEntity<?> createNewEvent(@RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }else {
            event.setStartDate(LocalDateTime.now());
            events.add(event);
            return ResponseEntity.status(201).body(new ApiResponse("event created successfully"));
        }
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllEvent() {
        if (events.isEmpty()){
            return ResponseEntity.status(40).body(new ApiResponse("there are no events registered at the moment"));
        }else {
            return ResponseEntity.status(200).body(events);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable int id, @RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }else {
            for (Event e : events) {
                if (e.getId() == id) {
                    e.setId(event.getId());
                    e.setCapacity(event.getCapacity());
                    if (event.getStartDate() != null){
                        e.setStartDate(event.getStartDate());
                    }
                    e.setDescription(event.getDescription());
                    if (event.getEndDate() != null){
                        e.setEndDate(event.getEndDate());
                    }
                    return ResponseEntity.status(200).body(new ApiResponse("event updated successfully"));
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable int id) {
        for (Event e : events) {
            if (e.getId() == id) {
                events.remove(e);
                return ResponseEntity.status(200).body(new ApiResponse("event deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event not found"));
    }

    @PutMapping("/update/capacity/{id}/{capacity}")
    public ResponseEntity<?> updateCapacity(@PathVariable int id, @PathVariable int capacity){
        if (capacity < 26){
            return ResponseEntity.status(400).body(new ApiResponse("capacity must be 26 or more"));
        }else {
            for (Event e : events) {
                if (e.getId() == id) {
                    e.setCapacity(capacity);
                    return ResponseEntity.status(200).body(new ApiResponse("capacity updated successfully"));
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event not found"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getEventById(@PathVariable int id){
        for (Event e : events) {
            if(e.getId() == id){
                return ResponseEntity.status(200).body(e);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("event not found"));
    }
}
