package tn.esprit.autoloc.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementDto;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    EquipementDto toDto(Equipement equipement);

    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipementDto dto);

    List<EquipementDto> toDtoList(List<Equipement> equipements);
}