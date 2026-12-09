package tn.esprit.autoloc.web.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import tn.esprit.autoloc.service.IPaiementService;
import tn.esprit.autoloc.web.dto.PaiementDto;
import tn.esprit.autoloc.web.mapper.PaiementMapper;

@SuppressWarnings("java:S4684")
@RestController
@RequestMapping("paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final IPaiementService paiementService;
    private final PaiementMapper paiementMapper;

    @GetMapping
    public List<PaiementDto> findAll() {
        return paiementMapper.toDtoList(paiementService.findAll());
    }

    @GetMapping("{id}")
    public PaiementDto findById(@PathVariable Long id) {
        return paiementMapper.toDto(paiementService.findById(id));
    }
}