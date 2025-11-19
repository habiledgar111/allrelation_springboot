package com.example.realtion.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.realtion.dto.SkillDTO;
import com.example.realtion.model.Skill;
import com.example.realtion.service.SkillService;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@AllArgsConstructor
@RequestMapping("/skill")
public class SkillController {
    private final SkillService skillService;

    @GetMapping
    public List<SkillDTO> getAllSkill(){
        return skillService.getAllSkill();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDetailedSkill(@PathVariable Long id){
        if(id == null){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        Skill skill = skillService.getDetailSkill(id);
        if(skill == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Skill Not Found");
        }
        return ResponseEntity.ok(skill);
    }

    @PostMapping
    public ResponseEntity<?> createSkill(@RequestBody SkillDTO skillDTO) {
        if(skillDTO == null){
            return ResponseEntity.noContent().build();
        }
        SkillDTO skill = skillService.createSkill(skillDTO);
        if(skill == null){
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(skill);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateSkill(@PathVariable Long id,@RequestBody SkillDTO skillDTO) {
        if (id == null){
            return ResponseEntity.noContent().build();
        }
        skillDTO.setId(id);
        SkillDTO skill = skillService.updateSkill(skillDTO);
        if(skill == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.accepted().body(skill);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSkill(@PathVariable Long id){
        if(id == null){
            return ResponseEntity.noContent().build();
        }
        if(!skillService.deleteSkill(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Skill Not Found");
        }
        return ResponseEntity.accepted().build();
    }
}
