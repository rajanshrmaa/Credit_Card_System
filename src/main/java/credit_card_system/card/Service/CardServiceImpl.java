package credit_card_system.card.Service;

import credit_card_system.card.Dto.CardRequest;
import credit_card_system.card.Dto.CardResponse;
import credit_card_system.card.Entity.Card;
import credit_card_system.card.Exception.CardNotFoundException;
import credit_card_system.card.Repository.CardRepository;
import credit_card_system.user.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final UserRepository userRepository;

    @Override
    public CardResponse createCard(CardRequest request) {

        if (!userRepository.existsById(request.getUserId())) {
            throw new RuntimeException("User does not exist");
        }

        Card card = Card.builder()
                .userId(request.getUserId())
                .cardNumber(generateCardNumber())
                .cardType(request.getCardType())
                .creditLimit(request.getCreditLimit())
                .availableLimit(request.getCreditLimit())
                .status("ACTIVE")
                .expiryDate(LocalDate.now().plusYears(5))
                .build();

        return mapToResponse(cardRepository.save(card));
    }

    @Override
    public CardResponse getCardById(String cardId) {

        Card card = cardRepository.findById(cardId)
                .orElseThrow(() ->
                        new CardNotFoundException("Card not found"));

        return mapToResponse(card);
    }

    @Override
    public List<CardResponse> getCardsByUser(Long userId) {

        return cardRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CardResponse blockCard(String cardId) {

        Card card = cardRepository.findById(cardId)
                .orElseThrow(() ->
                        new CardNotFoundException("Card not found"));

        card.setStatus("BLOCKED");

        return mapToResponse(cardRepository.save(card));
    }

    @Override
    public CardResponse unblockCard(String cardId) {

        Card card = cardRepository.findById(cardId)
                .orElseThrow(() ->
                        new CardNotFoundException("Card not found"));

        card.setStatus("ACTIVE");

        return mapToResponse(cardRepository.save(card));
    }

    @Override
    public CardResponse validateCard(String cardNumber) {

        Card card = cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() ->
                        new CardNotFoundException("Card not found"));

        return mapToResponse(card);
    }

    @Override
    public CardResponse updateLimit(
            String cardId,
            Double limit) {

        Card card = cardRepository.findById(cardId)
                .orElseThrow(() ->
                        new CardNotFoundException("Card not found"));

        card.setCreditLimit(limit);
        card.setAvailableLimit(limit);

        return mapToResponse(cardRepository.save(card));
    }

    private String generateCardNumber() {

        Random random = new Random();

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < 16; i++) {
            builder.append(random.nextInt(10));
        }

        return builder.toString();
    }

    private CardResponse mapToResponse(Card card) {

        return CardResponse.builder()
                .id(card.getId())
                .userId(card.getUserId())
                .cardNumber(card.getCardNumber())
                .cardType(card.getCardType())
                .creditLimit(card.getCreditLimit())
                .availableLimit(card.getAvailableLimit())
                .status(card.getStatus())
                .expiryDate(card.getExpiryDate())
                .build();
    }
}