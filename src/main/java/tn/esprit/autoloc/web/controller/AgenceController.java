package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculeCount;
import tn.esprit.autoloc.service.IAgenceEmployeService;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.service.IAgenceSimulationService;
import tn.esprit.autoloc.web.dto.AgenceDto;
import tn.esprit.autoloc.web.dto.AgenceEmployesDto;
import tn.esprit.autoloc.web.mapper.AgenceMapper;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@SuppressWarnings("java:S4684")
@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;
    private final IAgenceSimulationService simulationService;
    private final IAgenceEmployeService agenceEmployeService;
    private final AgenceMapper agenceMapper;
    private final EmployeMapper employeMapper;

    @GetMapping
    public List<AgenceDto> findAll() {
        return agenceMapper.toDtoList(agenceService.findAll());
    }

    @GetMapping("{id}")
    public AgenceDto findById(@PathVariable Long id) {
        return agenceMapper.toDto(agenceService.findById(id));
    }

    @PostMapping
    public ResponseEntity<AgenceDto> create(@Valid @RequestBody AgenceDto dto) {
        AgenceDto created = agenceMapper.toDto(agenceService.create(agenceMapper.toEntity(dto)));
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("{id}")
    public AgenceDto update(@PathVariable Long id, @Valid @RequestBody AgenceDto dto) {
        return agenceMapper.toDto(agenceService.update(id, agenceMapper.toEntity(dto)));
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
    }

    // ---- Chapitre 8 ----
    @GetMapping("{id}/simuler")
    public String simuler(@PathVariable Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return simulationService.simuler(id, jours, offre);
    }

    // ---- Chapitre 9 ----
    @PutMapping("{id}/employes")
    public AgenceDto updateAvecEmployes(@PathVariable Long id,
                                        @Valid @RequestBody AgenceEmployesDto dto) {
        Agence data = agenceMapper.toEntity(dto);
        data.setEmployes(employeMapper.toEntityList(dto.getEmployes()));
        return agenceMapper.toDto(agenceEmployeService.updateAvecEmployes(id, data));
    }

    // ---- Chapitre 11 ----
    @GetMapping("nom/{nom}")
    public AgenceDto findByNom(@PathVariable String nom) {
        return agenceMapper.toDto(agenceService.findByNom(nom));
    }

    @GetMapping("search")
    public List<AgenceDto> searchByAdresse(@RequestParam String adresse) {
        return agenceMapper.toDtoList(agenceService.findByAdresse(adresse));
    }

    @GetMapping("vehicules-count")
    public List<AgenceVehiculeCount> findAgencesWithVehiculeCount() {
        return agenceService.findAgencesWithVehiculeCount();
    }
}