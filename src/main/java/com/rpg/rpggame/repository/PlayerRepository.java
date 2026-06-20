package com.rpg.rpggame.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rpg.rpggame.player.Player;
import com.rpg.rpggame.repository.PlayerRepository;


public interface PlayerRepository extends JpaRepository<Player, Long> {
    
}
