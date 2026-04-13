package exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

public class JogoNotFoundAdvice {

    @ExceptionHandler(JogoNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String jogoNotFoundHandler(JogoNotFoundException ex) {return ex.getMessage();}
}
