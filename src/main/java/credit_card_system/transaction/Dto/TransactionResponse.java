package credit_card_system.transaction.Dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponse {

    private Long id;

    private String cardId;

    private Double amount;

    private String transactionType;

    private String merchant;

    private String status;

    private String description;

    private LocalDateTime transactionDate;
}
