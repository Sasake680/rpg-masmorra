package com.rpg.rpggame.Controller;


import com.rpg.rpggame.player.Player;
import com.rpg.rpggame.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    @Autowired
    private PlayerRepository repository;

    // Criar jogador
    @PostMapping
    public Player criar(@RequestBody Player player){
        return repository.save(player);
    }

    @GetMapping
    public List<Player> list(){
        return repository.findAll();
    }

    
}
