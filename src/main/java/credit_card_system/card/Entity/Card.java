package credit_card_system.card.Entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "cards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Card {

    @Id
    private String id;

    private Long userId;

    private String cardNumber;

    private String cardType;

    private Double creditLimit;

    private Double availableLimit;

    private String status;

    private LocalDate expiryDate;
}