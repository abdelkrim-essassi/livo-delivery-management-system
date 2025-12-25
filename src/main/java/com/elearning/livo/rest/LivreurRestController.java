package com.elearning.livo.rest;

import com.elearning.livo.dtos.LivreurDTO;
import com.elearning.livo.entities.Livreur;
import com.elearning.livo.services.LivreurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/livreurs")
public class LivreurRestController {

    private final LivreurService livreurService;

    public LivreurRestController(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @GetMapping
    public List<LivreurDTO> getAll() {
        return livreurService.getAllLivreurs().stream().map(l -> {
            LivreurDTO dto = new LivreurDTO();
            dto.setId(l.getId());
            dto.setNom(l.getNom());
            dto.setPrenom(l.getPrenom());
            dto.setTelephone(l.getTelephone());
            dto.setVehicule(l.getVehicule());
            return dto;
        }).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public LivreurDTO getById(@PathVariable Long id) {
        return livreurService.getLivreurById(id).map(l -> {
            LivreurDTO dto = new LivreurDTO();
            dto.setId(l.getId());
            dto.setNom(l.getNom());
            dto.setPrenom(l.getPrenom());
            dto.setTelephone(l.getTelephone());
            dto.setVehicule(l.getVehicule());
            return dto;
        }).orElse(null);
    }

    @PostMapping
    public LivreurDTO create(@RequestBody LivreurDTO dto) {
        Livreur l = new Livreur();
        l.setNom(dto.getNom());
        l.setPrenom(dto.getPrenom());
        l.setTelephone(dto.getTelephone());
        l.setVehicule(dto.getVehicule());
        Livreur saved = livreurService.saveLivreur(l);
        dto.setId(saved.getId());
        return dto;
    }

    @PutMapping("/{id}")
    public LivreurDTO update(@PathVariable Long id, @RequestBody LivreurDTO dto) {
        Livreur l = livreurService.getLivreurById(id).orElseThrow();
        l.setNom(dto.getNom());
        l.setPrenom(dto.getPrenom());
        l.setTelephone(dto.getTelephone());
        l.setVehicule(dto.getVehicule());
        livreurService.saveLivreur(l);
        return dto;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        livreurService.deleteLivreur(id);
    }
}
