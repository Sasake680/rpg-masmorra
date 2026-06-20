package com.rpg.rpggame.player;

import jakarta.persistence.*;
import lombok.Data;
import com.rpg.rpggame.player.Player;
import com.rpg.rpggame.repository.PlayerRepository;

@Entity
@Data
public class Player {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    @Enumerated(EnumType.STRING)
    private Classe classe;

    private int vida;
    private int ataque;
    private int defesa;

    private int nivel;
    private int experiencia;
}
