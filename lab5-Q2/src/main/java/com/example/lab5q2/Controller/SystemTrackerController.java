package com.example.lab5q2.Controller;

import com.example.lab5q2.API.ApiResponse;
import com.example.lab5q2.Model.SystemTracker;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/system")
public class SystemTrackerController {
    ArrayList<SystemTracker> systems = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<SystemTracker> getSystems() {
        return systems;
    }

    @PostMapping("/add")
    public ApiResponse addSystem(@RequestBody SystemTracker system) {
        systems.add(system);
        return new ApiResponse("System added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateSystem(@PathVariable int index, @RequestBody SystemTracker system) {
        systems.set(index, system);
        return new ApiResponse("System updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteSystem(@PathVariable int index) {
        systems.remove(index);
        return new ApiResponse("System deleted successfully");
    }
    @PutMapping("/changeStatus/{id}")
    public ApiResponse changeStatus(@PathVariable String id) {
        for (SystemTracker system : systems) {
            if (system.getId().equalsIgnoreCase(id)) {
                if (system.getStatus().equalsIgnoreCase("done")) {
                    system.setStatus("not done");
                } else {
                    system.setStatus("done");
                }
                return new ApiResponse("System status changed successfully");
            }
        }
        return new ApiResponse("System not found");
    }

    @GetMapping("/search/{title}")
    public SystemTracker searchByTitle(@PathVariable String title) {
            for (SystemTracker system : systems) {
                if (system.getTitle().equalsIgnoreCase(title)) {
                    return system;
                }
            }
            return null;
        }
    @GetMapping("/company/{companyName}")
    public ArrayList<SystemTracker> getByCompany(@PathVariable String companyName) {
        ArrayList<SystemTracker> companySystems = new ArrayList<>();
        for (SystemTracker system : systems) {
            if (system.getCompanyName().equalsIgnoreCase(companyName)) {
                companySystems.add(system);
            }
        }
        return companySystems;
    }
}
