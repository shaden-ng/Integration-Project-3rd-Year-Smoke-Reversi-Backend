package be.kdg.reversibackend.infrastructure.RabbitMQ.events;

import java.util.List;
import java.util.UUID;

public record StartGameRequestEvent(
        UUID lobbyId,
        UUID catalogGameId,
        String playerName,
        List<UUID> playerIds
) {}

//TODO add playernames