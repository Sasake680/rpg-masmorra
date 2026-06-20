package com.rpg.rpggame.repository;

import com.rpg.rpggame.enemy.Enemy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnemyRepository extends JpaRepository<Enemy, Long> {
    
}
