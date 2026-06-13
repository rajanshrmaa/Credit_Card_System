package credit_card_system.user.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder // Lombok annotation to generate getters, setters, and other utility methods
public class UserResponse {

    private Long id;

    private String name;

    private String email;

    private String mobile;

    private String role;
}