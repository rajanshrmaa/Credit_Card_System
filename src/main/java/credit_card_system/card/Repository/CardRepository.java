package credit_card_system.card.Repository;


import credit_card_system.card.Entity.Card;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface CardRepository
        extends MongoRepository<Card, String> {

    List<Card> findByUserId(Long userId);

    Optional<Card> findByCardNumber(String cardNumber);
}
