package com.elearning.livo.rest;

import com.elearning.livo.dtos.ProduitDTO;
import com.elearning.livo.entities.Produit;
import com.elearning.livo.services.ProduitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/produits")
public class ProduitRestController {

    private final ProduitService produitService;

    public ProduitRestController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public List<ProduitDTO> getAll() {
        return produitService.getAllProduits().stream().map(p -> {
            ProduitDTO dto = new ProduitDTO();
            dto.setId(p.getId());
            dto.setNom(p.getNom());
            dto.setDescription(p.getDescription());
            dto.setPrix(p.getPrix());
            return dto;
        }).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ProduitDTO getById(@PathVariable Long id) {
        return produitService.getProduitById(id).map(p -> {
            ProduitDTO dto = new ProduitDTO();
            dto.setId(p.getId());
            dto.setNom(p.getNom());
            dto.setDescription(p.getDescription());
            dto.setPrix(p.getPrix());
            return dto;
        }).orElse(null);
    }

    @PostMapping
    public ProduitDTO create(@RequestBody ProduitDTO dto) {
        Produit p = new Produit();
        p.setNom(dto.getNom());
        p.setDescription(dto.getDescription());
        p.setPrix(dto.getPrix());
        Produit saved = produitService.saveProduit(p);
        dto.setId(saved.getId());
        return dto;
    }

    @PutMapping("/{id}")
    public ProduitDTO update(@PathVariable Long id, @RequestBody ProduitDTO dto) {
        Produit p = produitService.getProduitById(id).orElseThrow();
        p.setNom(dto.getNom());
        p.setDescription(dto.getDescription());
        p.setPrix(dto.getPrix());
        produitService.saveProduit(p);
        return dto;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        produitService.deleteProduit(id);
    }
}
