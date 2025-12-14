//package be.kdg.reversibackend.api.dto.game;
//
//import jakarta.validation.constraints.NotNull;
//import org.jmolecules.ddd.annotation.ValueObject;
//
//import java.util.UUID;
//
//@ValueObject
//public record NewGameDto (@NotNull(message = "player1Id is required") UUID player1Id, UUID player2Id){
//    public NewGameDto {
//        if (player1Id != null && player1Id.equals(player2Id)) {
//            throw new IllegalArgumentException("Players must be different");
//        }
//    }
//}
