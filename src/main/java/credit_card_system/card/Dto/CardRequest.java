package credit_card_system.card.Dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CardRequest {

    @NotNull
    private Long userId;

    private String cardType;

    private Double creditLimit;
}
