package be.kdg.reversibackend.api.dto.ai;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AiPlayerResponse(
        @JsonProperty("game_name")
        String gameName,
        @JsonProperty("row")
        int row,
        @JsonProperty("col")
        int column,
        @JsonProperty("game_status")
        String gameStatus
) {}
