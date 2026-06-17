package credit_card_system.card.Controller;

import io.swagger.v3.oas.annotations.tags.Tag;

import credit_card_system.card.Dto.CardRequest;
import credit_card_system.card.Dto.CardResponse;
import credit_card_system.card.Service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(
        name = "Card APIs",
        description = "Card Management Operations"
)
@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PostMapping("/create")
    public CardResponse createCard(
            @Valid @RequestBody CardRequest request) {

        return cardService.createCard(request);
    }

    @PutMapping("/limit/{cardId}")
    public CardResponse updateLimit(
            @PathVariable String cardId,
            @RequestParam Double limit) {

        return cardService.updateLimit(cardId, limit);
    }

    @GetMapping("/{id}")
    public CardResponse getCard(
            @PathVariable String id) {

        return cardService.getCardById(id);
    }

    @GetMapping("/user/{userId}")
    public List<CardResponse> getUserCards(
            @PathVariable Long userId) {

        return cardService.getCardsByUser(userId);
    }

    @PutMapping("/block/{cardId}")
    public CardResponse blockCard(
            @PathVariable String cardId) {

        return cardService.blockCard(cardId);
    }

    @PutMapping("/unblock/{cardId}")
    public CardResponse unblockCard(
            @PathVariable String cardId) {

        return cardService.unblockCard(cardId);
    }

    @GetMapping("/validate/{cardNumber}")
    public CardResponse validateCard(
            @PathVariable String cardNumber) {

        return cardService.validateCard(cardNumber);
    }
}
