package com.studentapi.dto;
import jakarta.validation.constraints.*;
public record CourseRequest(@NotBlank @Size(max=100) String code, @NotBlank @Size(max=100) String title) {}
