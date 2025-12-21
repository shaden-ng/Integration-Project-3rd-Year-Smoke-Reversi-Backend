package be.kdg.reversibackend.domain.exceptions;

public class AiPlayerException extends RuntimeException {
    public AiPlayerException(String message) {
        super("Ai Player exception! " + message);
    }
}
