package tn.esprit.autoloc.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDto;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(source = "agence.idAgence", target = "agenceId")
    EmployeDto toDto(Employe employe);

    @Mapping(target = "agence", expression = "java(toAgence(dto.getAgenceId()))")
    Employe toEntity(EmployeDto dto);

    List<EmployeDto> toDtoList(List<Employe> employes);

    List<Employe> toEntityList(List<EmployeDto> dtos);

    default Agence toAgence(Long agenceId) {
        if (agenceId == null) {
            return null;
        }
        Agence agence = new Agence();
        agence.setIdAgence(agenceId);
        return agence;
    }
}