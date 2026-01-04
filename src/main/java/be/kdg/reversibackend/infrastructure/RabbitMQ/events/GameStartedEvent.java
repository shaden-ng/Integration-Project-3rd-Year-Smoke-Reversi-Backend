package be.kdg.reversibackend.infrastructure.RabbitMQ.events;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;


public record GameStartedEvent(
        UUID eventId,
        LocalDateTime timestamp,
        UUID lobbyId,
        UUID catalogGameId,
        UUID gameInstanceId,
        List<UUID> playerIds
)   implements GameEvent {
    @Override
    public GameEventType eventType() {
        return GameEventType.GAME_STARTED;
    }
}