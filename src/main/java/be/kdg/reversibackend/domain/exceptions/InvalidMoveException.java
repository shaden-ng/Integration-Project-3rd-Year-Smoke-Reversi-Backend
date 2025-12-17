package be.kdg.reversibackend.domain.exceptions;

public class InvalidMoveException extends RuntimeException {
    public InvalidMoveException(String message) {
        super("Invalid Move! : " + message);
    }
}
