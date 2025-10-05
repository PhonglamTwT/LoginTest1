package DTO;

import lombok.Data;

@Data
public class AuthResponseDTO {
    private String token;
    private String type = "Bearer";
    private String email;
    private String name;
    private String role;
}
