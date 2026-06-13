package credit_card_system.transaction.Exception;

public class InsufficientLimitException
        extends RuntimeException {

    public InsufficientLimitException(String message) {
        super(message);
    }
}
