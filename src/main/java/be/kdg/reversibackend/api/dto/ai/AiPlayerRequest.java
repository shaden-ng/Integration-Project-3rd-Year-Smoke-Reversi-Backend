package be.kdg.reversibackend.api.dto.ai;

import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.board.ReversiBoard;
import be.kdg.reversibackend.domain.game.Game;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public record AiPlayerRequest (
        @JsonProperty("game_id") String gameId,
        @JsonProperty("game_name") String gameName,
        @JsonProperty("difficulty") String difficulty,
        @JsonProperty("board") List<List<String>> board,
        @JsonProperty("current_player") String currentPlayer,
        @JsonProperty("ai_player") String AIPlayer
){
    public static AiPlayerRequest fromDomain(Game game, Disc aiDisc) {

        return new AiPlayerRequest(
                game.getGameId().toString(),
                "REVERSI",
                "MEDIUM", // maybe adjustable (not yet implemented)
                convertBoardToList(game.getBoard()),
                game.getCurrentTurn().toString(),
                aiDisc.toString()
        );
    }

    private static List<List<String>> convertBoardToList(ReversiBoard board) {
        List<List<String>> result = new ArrayList<>();

        for (int r = 0; r < ReversiBoard.BOARD_SIZE; r++) {
            List<String> row = new ArrayList<>();
            for (int c = 0; c < ReversiBoard.BOARD_SIZE; c++) {
                row.add(board.getCells()[r][c].name());
            }
            result.add(row);
        }

        return result;
    }
}
