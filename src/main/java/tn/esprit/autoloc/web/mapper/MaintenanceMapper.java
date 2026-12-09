package tn.esprit.autoloc.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.MaintenanceDto;

@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(source = "vehicule.idVehicule", target = "vehiculeId")
    MaintenanceDto toDto(Maintenance maintenance);

    @Mapping(target = "vehicule", expression = "java(toVehicule(dto.getVehiculeId()))")
    Maintenance toEntity(MaintenanceDto dto);

    List<MaintenanceDto> toDtoList(List<Maintenance> maintenances);

    default Vehicule toVehicule(Long id) {
        if (id == null) {
            return null;
        }
        Vehicule v = new Vehicule();
        v.setIdVehicule(id);
        return v;
    }
}