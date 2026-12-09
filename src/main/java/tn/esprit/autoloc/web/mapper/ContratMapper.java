package tn.esprit.autoloc.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDto;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    ContratDto toDto(Contrat contrat);

    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratDto dto);

    List<ContratDto> toDtoList(List<Contrat> contrats);
}