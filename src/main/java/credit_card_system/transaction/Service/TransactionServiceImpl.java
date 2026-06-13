package credit_card_system.transaction.Service;


import credit_card_system.card.Entity.Card;
import credit_card_system.card.Repository.CardRepository;
import credit_card_system.transaction.Dto.PaymentRequest;
import credit_card_system.transaction.Dto.TransactionRequest;
import credit_card_system.transaction.Dto.TransactionResponse;
import credit_card_system.transaction.Entity.Transaction;
import credit_card_system.transaction.Exception.InsufficientLimitException;
import credit_card_system.transaction.Repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl
        implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final CardRepository cardRepository;

    @Override
    public TransactionResponse debit(
            TransactionRequest request) {

        Card card = cardRepository.findById(
                        request.getCardId())
                .orElseThrow(() ->
                        new RuntimeException("Card not found"));

        if ("BLOCKED".equals(card.getStatus())) {
            throw new RuntimeException("Card is blocked");
        }

        if (card.getAvailableLimit() <
                request.getAmount()) {

            throw new InsufficientLimitException(
                    "Insufficient credit limit");
        }

        card.setAvailableLimit(
                card.getAvailableLimit()
                        - request.getAmount());

        cardRepository.save(card);

        Transaction transaction =
                Transaction.builder()
                        .cardId(card.getId())
                        .amount(request.getAmount())
                        .transactionType("DEBIT")
                        .merchant(request.getMerchant())
                        .status("SUCCESS")
                        .description(request.getDescription())
                        .transactionDate(
                                LocalDateTime.now())
                        .build();

        return mapToResponse(
                transactionRepository.save(transaction));
    }

    @Override
    public TransactionResponse credit(
            PaymentRequest request) {

        Card card = cardRepository.findById(
                        request.getCardId())
                .orElseThrow(() ->
                        new RuntimeException("Card not found"));

        double updatedLimit =
                card.getAvailableLimit()
                        + request.getAmount();

        if (updatedLimit >
                card.getCreditLimit()) {

            updatedLimit =
                    card.getCreditLimit();
        }

        card.setAvailableLimit(updatedLimit);

        cardRepository.save(card);

        Transaction transaction =
                Transaction.builder()
                        .cardId(card.getId())
                        .amount(request.getAmount())
                        .transactionType("CREDIT")
                        .merchant("BANK PAYMENT")
                        .status("SUCCESS")
                        .description("Card bill payment")
                        .transactionDate(
                                LocalDateTime.now())
                        .build();

        return mapToResponse(
                transactionRepository.save(transaction));
    }

    @Override
    public List<TransactionResponse>
    getTransactions(String cardId) {

        return transactionRepository
                .findByCardId(cardId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private TransactionResponse mapToResponse(
            Transaction transaction) {

        return TransactionResponse.builder()
                .id(transaction.getId())
                .cardId(transaction.getCardId())
                .amount(transaction.getAmount())
                .transactionType(
                        transaction.getTransactionType())
                .merchant(transaction.getMerchant())
                .status(transaction.getStatus())
                .description(
                        transaction.getDescription())
                .transactionDate(
                        transaction.getTransactionDate())
                .build();
    }
}