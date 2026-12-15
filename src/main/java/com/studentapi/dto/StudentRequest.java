package com.studentapi.dto;
import jakarta.validation.constraints.*;
public record StudentRequest(@NotBlank @Size(max=100) String name, @NotBlank @Size(max=160) @Email String email) {}
