package com.rpg.rpggame.enemy;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Enemy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String nome;
    private int vida;
    private int ataque;
    private int defesa;
}
