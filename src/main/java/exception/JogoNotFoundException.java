package exception;

public class JogoNotFoundException extends RuntimeException {
    public JogoNotFoundException(Long id) {
        super("Não conseguimos achar seu jogo " + id);
    }
}
