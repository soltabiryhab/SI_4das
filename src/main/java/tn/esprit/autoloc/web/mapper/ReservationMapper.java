package tn.esprit.autoloc.web.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.ReservationDto;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "client.idClient", target = "clientId")
    @Mapping(source = "vehicule.idVehicule", target = "vehiculeId")
    @Mapping(source = "contrat.idContrat", target = "contratId")
    ReservationDto toDto(Reservation reservation);

    @Mapping(target = "client", expression = "java(toClient(dto.getClientId()))")
    @Mapping(target = "vehicule", expression = "java(toVehicule(dto.getVehiculeId()))")
    @Mapping(target = "contrat", expression = "java(toContrat(dto.getContratId()))")
    Reservation toEntity(ReservationDto dto);

    List<ReservationDto> toDtoList(List<Reservation> reservations);

    default Client toClient(Long id) {
        if (id == null) {
            return null;
        }
        Client c = new Client();
        c.setIdClient(id);
        return c;
    }

    default Vehicule toVehicule(Long id) {
        if (id == null) {
            return null;
        }
        Vehicule v = new Vehicule();
        v.setIdVehicule(id);
        return v;
    }

    default Contrat toContrat(Long id) {
        if (id == null) {
            return null;
        }
        Contrat c = new Contrat();
        c.setIdContrat(id);
        return c;
    }
}