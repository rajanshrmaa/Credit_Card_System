package credit_card_system.transaction.Repository;


import credit_card_system.transaction.Entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    List<Transaction> findByCardId(String cardId);
}