package tn.esprit.autoloc.web.controller;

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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratDto;
import tn.esprit.autoloc.web.mapper.ContratMapper;

@SuppressWarnings("java:S4684")
@RestController
@RequestMapping("contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;
    private final ContratMapper contratMapper;

    @GetMapping
    public List<ContratDto> findAll() {
        return contratMapper.toDtoList(contratService.findAll());
    }

    @GetMapping("{id}")
    public ContratDto findById(@PathVariable Long id) {
        return contratMapper.toDto(contratService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ContratDto> create(@Valid @RequestBody ContratDto dto) {
        ContratDto created = contratMapper.toDto(contratService.create(contratMapper.toEntity(dto)));
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("{id}")
    public ContratDto update(@PathVariable Long id, @Valid @RequestBody ContratDto dto) {
        return contratMapper.toDto(contratService.update(id, contratMapper.toEntity(dto)));
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        contratService.deleteById(id);
    }

    // ---- Chapitre 11 ----
    @GetMapping("annee-en-cours")
    public List<ContratDto> findSignedThisYear() {
        return contratMapper.toDtoList(contratService.findSignedThisYear());
    }
}