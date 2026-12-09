package tn.esprit.autoloc.web.controller;

import java.math.BigDecimal;
import java.util.List;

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

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

@SuppressWarnings("java:S4684")
@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @GetMapping
    public List<VehiculeDto> findAll() {
        return vehiculeMapper.toDtoList(vehiculeService.findAll());
    }

    @GetMapping("{id}")
    public VehiculeDto findById(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<VehiculeDto> create(@Valid @RequestBody VehiculeDto dto) {
        VehiculeDto created = vehiculeMapper.toDto(vehiculeService.create(vehiculeMapper.toEntity(dto)));
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("{id}")
    public VehiculeDto update(@PathVariable Long id, @Valid @RequestBody VehiculeDto dto) {
        return vehiculeMapper.toDto(vehiculeService.update(id, vehiculeMapper.toEntity(dto)));
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    // ---- Chapitre 11 ----
    @GetMapping("tarif-min")
    public List<VehiculeDto> findByTarifMin(@RequestParam BigDecimal tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.findByTarifMin(tarif));
    }

    @GetMapping("immatriculation/{immatriculation}")
    public VehiculeDto findByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeMapper.toDto(vehiculeService.findByImmatriculation(immatriculation));
    }

    @GetMapping("agence-effectif")
    public List<VehiculeDto> findByAgenceEffectif(@RequestParam int effectif) {
        return vehiculeMapper.toDtoList(vehiculeService.findByAgenceEffectifMin(effectif));
    }

    @GetMapping("marques")
    public List<String> findMarques() {
        return vehiculeService.findMarques();
    }

    @GetMapping("tarif-superieur-moyenne")
    public List<VehiculeDto> findTarifSuperieurMoyenne() {
        return vehiculeMapper.toDtoList(vehiculeService.findTarifSuperieurMoyenne());
    }

    @PostMapping("default")
    public ResponseEntity<VehiculeDto> createDefault() {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeMapper.toDto(vehiculeService.createDefault()));
    }
}