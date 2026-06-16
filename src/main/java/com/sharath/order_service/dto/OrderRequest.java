package com.sharath.order_service.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {

    @NonNull
    @NotBlank
    private String customerName;

    @NotNull
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.com$",
            message = "Email must contain @ and end with .com"
    )
    private String email;

    @Size(min = 10,max = 10)
    private String mobile;

    @NotNull
    @NotBlank
    private String orderName;

    @Positive(message = "Amount should be greater than 0")
    private Double amount;
}
