package com.rpg.rpggame.combat;

import com.rpg.rpggame.enemy.Enemy;
import com.rpg.rpggame.player.Player;
import com.rpg.rpggame.repository.EnemyRepository;
import com.rpg.rpggame.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/combat")
public class CombatController {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private EnemyRepository enemyRepository;

    @PostMapping("/attack")
    public String ataque(@RequestParam Long playerId, @RequestParam Long enemyId) {

    Player player = playerRepository.findById(playerId).orElseThrow();
    Enemy enemy = enemyRepository.findById(enemyId).orElseThrow();

    // Player ataca
    int danoPlayer = player.getAtaque() - enemy.getDefesa();
    if (danoPlayer <= 0) danoPlayer = 1;

    enemy.setVida(enemy.getVida() - danoPlayer);

    String resultado = "Player causou " + danoPlayer + " de dano! ";

    // Se inimigo ainda está vivo
    if (enemy.getVida() > 0) {

        int danoEnemy = enemy.getAtaque() - player.getDefesa();
        if (danoEnemy <= 0) danoEnemy = 1;

        player.setVida(player.getVida() - danoEnemy);

        resultado += "Inimigo causou " + danoEnemy + " de dano!";
    } else {
        resultado += "Inimigo morreu!";

        // GANHAR XP

        int xpGanhar = 50;
        player.setExperiencia(player.getExperiencia() + xpGanhar);
         resultado += "Ganhou" + xpGanhar + "XP!";
    }

    // SUBIR DE NÍVEL
    if(player.getExperiencia() >= 100){
        player.setNivel(player.getNivel()  + 1);
        player.setExperiencia(0);

        // AUMENTAR ATRIBUTOS

        player.setVida(player.getVida() + 20);
        player.setAtaque(player.getAtaque() + 5);
        player.setDefesa(player.getDefesa() + 2);

        resultado += "Subiu de Nível!";

    }


    // SALVAR SEMPRE
    playerRepository.save(player);
    enemyRepository.save(enemy);

    return resultado;
}

    
}   
