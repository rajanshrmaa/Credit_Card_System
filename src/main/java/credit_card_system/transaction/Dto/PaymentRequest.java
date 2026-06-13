package credit_card_system.transaction.Dto;

import lombok.Data;

@Data
public class PaymentRequest {

    private String cardId;

    private Double amount;
}
