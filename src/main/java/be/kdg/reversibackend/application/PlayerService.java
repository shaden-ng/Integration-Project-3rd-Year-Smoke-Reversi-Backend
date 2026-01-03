package be.kdg.reversibackend.application;

import be.kdg.reversibackend.domain.*;
import be.kdg.reversibackend.domain.exceptions.NotFoundException;
import be.kdg.reversibackend.domain.player.Player;
import be.kdg.reversibackend.domain.player.PlayerId;
import be.kdg.reversibackend.domain.player.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class PlayerService {
    private final PlayerRepository dbPlayerRepository;

    public PlayerService(PlayerRepository dbPlayerRepository) {
        this.dbPlayerRepository = dbPlayerRepository;
    }

    public Player getPlayer(PlayerId id) {
        return dbPlayerRepository.getPlayer(id).orElseThrow(() -> new NotFoundException("Player Not Found with id: " + id));
    }


    public Player createPlayer(String playerName, Disc disc, boolean isAI) {
        Player player = new Player(
                new PlayerId(UUID.randomUUID()),
                playerName,
                disc,
                isAI
        );
        return dbPlayerRepository.addPlayer(player);
    }

    public Player createPlayerFromPlatform(PlayerId playerId, String playerName, Disc disc, boolean isAI) {
        Player player = new Player(
                playerId,
                playerName,
                disc,
                isAI
        );
        return dbPlayerRepository.addPlayer(player);
    }
}
