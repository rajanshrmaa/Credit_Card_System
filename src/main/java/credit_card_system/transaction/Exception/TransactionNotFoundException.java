package credit_card_system.transaction.Exception;

public class TransactionNotFoundException
        extends RuntimeException {

    public TransactionNotFoundException(String message) {
        super(message);
    }
}
