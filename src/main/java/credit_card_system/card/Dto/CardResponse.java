package credit_card_system.card.Dto;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class CardResponse {

    private String id;

    private Long userId;

    private String cardNumber;

    private String cardType;

    private Double creditLimit;

    private Double availableLimit;

    private String status;

    private LocalDate expiryDate;
}