package be.kdg.reversibackend.infrastructure.player.jpa;

import be.kdg.reversibackend.domain.Disc;
import be.kdg.reversibackend.domain.player.Player;
import be.kdg.reversibackend.domain.player.PlayerId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Table(name = "players")
@Entity
public class JpaPlayerEntity {
    @Id
    private UUID id;
    private String playerName;
    private String disc;

    public JpaPlayerEntity() {} // JPA constructor

    public JpaPlayerEntity(UUID id, String playerName, String disc) {
        this.id = id;
        this.playerName = playerName;
        this.disc = disc;
    }

    public static JpaPlayerEntity fromDomain(Player player) {
        JpaPlayerEntity entity = new JpaPlayerEntity(
                player.getPlayerId().id(),
                player.getPlayerName(),
                player.getDisc().toString()
        );
        return entity;
    }

    public Player toDomain() {
        return new Player(
                new PlayerId(id),
                playerName,
                Disc.valueOf(disc.toUpperCase())
        );
    }
}
