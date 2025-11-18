package com.example.realtion.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.realtion.dto.SkillDTO;
import com.example.realtion.dto.mapper.SkillMapper;
import com.example.realtion.model.Skill;
import com.example.realtion.repo.SkillRepo;
import com.example.realtion.util.Updater;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SkillService {

    private final SkillRepo skillRepo;
    private final SkillMapper skillMapper;

    public SkillDTO createSkill(SkillDTO skillDto){
        Skill skill = new Skill();
        skill.setName(skillDto.getName());
        return skillMapper.toDto(skillRepo.save(skill));
    }

    public List<SkillDTO> getAllSkill(){
        return skillMapper.toDto(skillRepo.findAll());
    }

    public Skill getDetailSkill(Long id){
        return skillRepo.findById(id).orElse(null);
    }

    public SkillDTO updateSkill(SkillDTO skillDto){
        Skill skill = getDetailSkill(skillDto.getId());
        if (skill == null){
            return null;
        }
        Updater.updateByFieldChecker(skillDto, skill);
        return skillMapper.toDto(skillRepo.save(skill));
    }

    public Boolean deleteSkill(Long id){
        Skill skill = getDetailSkill(id);
        if (skill == null){
            return false;
        }
        skillRepo.delete(skill);
        return true;
    }
}
