package credit_card_system.transaction.Dto;

import lombok.Data;

@Data
public class TransactionRequest {

    private String cardId;

    private Double amount;

    private String merchant;

    private String description;
}
