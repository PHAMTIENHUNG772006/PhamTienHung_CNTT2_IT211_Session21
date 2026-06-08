package com.example.base_spring_boot.models.dtos.req;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenRefreshRequest {

    @NotBlank(message = "Refresh Token không được để trống")
    private String refreshToken;
}