    package com.example.realtion.dto.mapper;

    import java.util.List;

    import org.mapstruct.Mapper;

    import com.example.realtion.model.Skill;

    import com.example.realtion.dto.SkillDTO;

    @Mapper(componentModel = "spring")
    public interface SkillMapper {
        SkillDTO toDto(Skill skill);
        List<SkillDTO> toDto(List<Skill>skill);
    }
