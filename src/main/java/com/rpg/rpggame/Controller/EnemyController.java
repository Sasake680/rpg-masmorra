package com.rpg.rpggame.Controller;

import com.rpg.rpggame.enemy.Enemy;
import com.rpg.rpggame.repository.EnemyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/enemies")
public class EnemyController {
    @Autowired
    private EnemyRepository repository;

    @PostMapping
    public Enemy criar(@RequestBody Enemy enemy){
        return repository.save(enemy);
    }

    @GetMapping
    public List<Enemy> lista(){
        return repository.findAll();
    }
}
