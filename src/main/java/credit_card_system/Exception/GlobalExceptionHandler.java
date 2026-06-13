package credit_card_system.Exception;


import credit_card_system.card.Exception.CardNotFoundException;
import credit_card_system.transaction.Exception.InsufficientLimitException;
import credit_card_system.user.Exception.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleUserNotFound(
            UserNotFoundException ex) {

        return ex.getMessage();
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleRuntime(
            RuntimeException ex) {

        return ex.getMessage();
    }

    @ExceptionHandler(CardNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleCardNotFound(
            CardNotFoundException ex) {

        return ex.getMessage();
    }

    @ExceptionHandler(InsufficientLimitException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleLimitException(
            InsufficientLimitException ex) {

        return ex.getMessage();
    }
}
