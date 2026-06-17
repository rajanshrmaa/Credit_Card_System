package credit_card_system.transaction.Controller;

import credit_card_system.transaction.Dto.PaymentRequest;
import credit_card_system.transaction.Dto.TransactionRequest;
import credit_card_system.transaction.Dto.TransactionResponse;
import credit_card_system.transaction.Service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
@Tag(
        name = "Transaction APIs",
        description = "Transaction Operations"
)
@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService
            transactionService;

    @PostMapping("/debit")
    public TransactionResponse debit(
            @RequestBody TransactionRequest request) {

        return transactionService.debit(request);
    }

    @PostMapping("/credit")
    public TransactionResponse credit(
            @RequestBody PaymentRequest request) {

        return transactionService.credit(request);
    }

    @GetMapping("/{cardId}")
    public List<TransactionResponse>
    getTransactions(
            @PathVariable String cardId) {

        return transactionService
                .getTransactions(cardId);
    }
}
