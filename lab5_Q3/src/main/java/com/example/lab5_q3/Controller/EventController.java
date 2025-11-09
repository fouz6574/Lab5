package com.example.lab5_q3.Controller;

import com.example.lab5_q3.API.ApiResponse;
import com.example.lab5_q3.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event) {
        events.add(event);
        return new ApiResponse(" Event added successfully");
    }

    @GetMapping("/get")
    public ArrayList<Event> getAllEvents() {
        return events;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateEvent(@PathVariable int index, @RequestBody Event event) {
        events.set(index, event);
        return new ApiResponse("Event updated successfully");
    }


    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index) {
        events.remove(index);
        return new ApiResponse("Event deleted successfully");
    }

    @PutMapping("/change/{id}/{capacity}")
    public ApiResponse changeCapacity(@PathVariable String id, @PathVariable int capacity) {
        for (Event e : events) {
            if (e.getId().equalsIgnoreCase(id)) {
                e.setCapacity(capacity);
                return new ApiResponse("Event capacity updated successfully");
            }
        }
        return new ApiResponse("Event not found");
    }

    @GetMapping("/search/{id}")
    public Event searchEvent(@PathVariable String id) {
        for (Event eve : events) {
            if (eve.getId().equalsIgnoreCase(id)) {
                return eve;
            }
        }
        return null;
    }
}
