package be.kdg.reversibackend.api.dto;

import be.kdg.reversibackend.domain.Disc;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record AiPlayerRequest (
        @JsonProperty("game_id") String gameId,
        @JsonProperty("game_name") String gameName,
        @JsonProperty("difficulty") String difficulty,
        @JsonProperty("board") List<List<String>> board,
        @JsonProperty("current_player") String currentPlayer,
        @JsonProperty("ai_player") String AIPlayer
){ }
