package credit_card_system.card.Service;

import credit_card_system.card.Dto.CardRequest;
import credit_card_system.card.Dto.CardResponse;

import java.util.List;

public interface CardService {

    CardResponse createCard(CardRequest request);

    CardResponse getCardById(String cardId);

    List<CardResponse> getCardsByUser(Long userId);

    CardResponse blockCard(String cardId);

    CardResponse unblockCard(String cardId);

    CardResponse validateCard(String cardNumber);

    CardResponse updateLimit(String cardId, Double limit);
}
