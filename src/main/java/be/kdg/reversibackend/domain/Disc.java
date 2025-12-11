package be.kdg.reversibackend.domain;

public enum Disc {
    BLACK,WHITE,EMPTY;

    public Disc opposite() {
        return switch (this) {
            case BLACK -> WHITE;
            case WHITE -> BLACK;
            default -> EMPTY;
        };
    }
}
