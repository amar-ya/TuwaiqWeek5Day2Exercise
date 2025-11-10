package org.example.projecttrackervalidate.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
@AllArgsConstructor
public class TaskTracker
{
    @NotNull(message = "ID cannot be null")
    @Min(value = 100, message = "ID must be greater than or equal to 100")
    private int id;
    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 6, message = "Title must be at least 6 characters long")
    private String title;
    @NotEmpty(message = "Description cannot be empty")
    @Size(min = 9, message = "Description must be at least 9 characters long")
    private String description;
    @NotEmpty(message = "status can't be empty")
    @Pattern(regexp = "^(Not Started|in Progress|Completed)$", message = "Status must be either (Not Started | in Progress | Completed)")
    private String status;
    @NotEmpty(message = "company name can't be empty")
    @Size(min = 7, message = "Company name must be at least 7 characters long")
    private String companyName;
}
