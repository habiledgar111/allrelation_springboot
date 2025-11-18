package com.example.realtion.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.realtion.model.Skill;

public interface SkillRepo extends JpaRepository<Skill, Long> {
    
}
