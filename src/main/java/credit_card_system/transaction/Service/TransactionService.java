package credit_card_system.transaction.Service;



import credit_card_system.transaction.Dto.PaymentRequest;
import credit_card_system.transaction.Dto.TransactionRequest;
import credit_card_system.transaction.Dto.TransactionResponse;

import java.util.List;

public interface TransactionService {

    TransactionResponse debit(TransactionRequest request);

    TransactionResponse credit(PaymentRequest request);

    List<TransactionResponse> getTransactions(String cardId);
}
