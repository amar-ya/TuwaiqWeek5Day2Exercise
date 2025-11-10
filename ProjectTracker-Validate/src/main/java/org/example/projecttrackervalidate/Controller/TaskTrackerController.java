package org.example.projecttrackervalidate.Controller;

import jakarta.validation.Valid;
import org.example.projecttrackervalidate.Api.ApiResponse;
import org.example.projecttrackervalidate.Model.TaskTracker;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task-tracker")
public class TaskTrackerController
{
    ArrayList<TaskTracker> tasks = new ArrayList<>();

    @PostMapping("/add")
    public ResponseEntity<?> createNewTask(@RequestBody @Valid TaskTracker taskTracker, Errors errors)
    {
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }else {
            tasks.add(taskTracker);
            return ResponseEntity.status(201).body(new ApiResponse("Task tracker created successfully"));
        }
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllTasks(){
        return ResponseEntity.status(200).body(tasks);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTaskById(@PathVariable int id, @RequestBody @Valid TaskTracker taskTracker, Errors errors)
    {
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }else {
            for (TaskTracker task : tasks) {
                if (task.getId() == id) {
                    task.setId(id);
                    task.setTitle(taskTracker.getTitle());
                    task.setDescription(taskTracker.getDescription());
                    task.setStatus(taskTracker.getStatus());
                    task.setCompanyName(taskTracker.getCompanyName());
                    return ResponseEntity.status(200).body(new ApiResponse("Task tracker updated successfully"));
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Task tracker not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTaskById(@PathVariable int id) {
        for (TaskTracker task : tasks) {
            if (task.getId() == id) {
                tasks.remove(task);
                return ResponseEntity.status(200).body(new ApiResponse("Task tracker deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Task tracker not found"));
    }

    @PutMapping("/status/in-progress/{id}")
    public ResponseEntity<?> updateTaskStatusToInProgress(@PathVariable int id) {
        for(TaskTracker task : tasks) {
            if(task.getId() == id) {
                if (task.getStatus().equals("Completed")) {
                    return ResponseEntity.status(400).body(new ApiResponse("Task tracker already completed"));
                }else {
                    task.setStatus("in Progress");
                    return ResponseEntity.status(200).body(new ApiResponse("Task status updated to in Progress"));
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Task tracker not found"));
    }

    @PutMapping("/status/completed/{id}")
    public ResponseEntity<?> updateTaskStatusToCompleted(@PathVariable int id) {
        for(TaskTracker task : tasks) {
            if(task.getId() == id) {
                if (task.getStatus().equals("in Progress")) {
                    task.setStatus("Completed");
                    return ResponseEntity.status(200).body(new ApiResponse("Task status updated to in Progress"));
                }else {
                    return ResponseEntity.status(400).body(new ApiResponse("Task is not in progress"));
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Task tracker not found"));
    }

    @GetMapping("/get/company-name/{name}")
    public ResponseEntity<?> getTaskByCompanyName(@PathVariable String name) {
        ArrayList<TaskTracker> tasksOfACompany = new ArrayList<>();
        for (TaskTracker task : tasks) {
            if (task.getCompanyName().equals(name)) {
                tasksOfACompany.add(task);
            }
        }
        if (tasksOfACompany.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Task tracker not found"));
        }else {
            return ResponseEntity.status(200).body(tasksOfACompany);
        }
    }

}
