package credit_card_system.card.Exception;

public class CardNotFoundException
        extends RuntimeException {

    public CardNotFoundException(String message) {
        super(message);
    }
}
