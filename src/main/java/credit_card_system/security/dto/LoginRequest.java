package credit_card_system.security.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String password;
}
