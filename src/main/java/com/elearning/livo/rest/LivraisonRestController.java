package com.elearning.livo.rest;

import com.elearning.livo.dtos.LivraisonDTO;
import com.elearning.livo.entities.Livraison;
import com.elearning.livo.entities.Livreur;
import com.elearning.livo.entities.Client;
import com.elearning.livo.entities.Produit;
import com.elearning.livo.services.LivraisonService;
import com.elearning.livo.services.LivreurService;
import com.elearning.livo.services.ClientService;
import com.elearning.livo.services.ProduitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/livraisons")
public class LivraisonRestController {

    private final LivraisonService livraisonService;
    private final LivreurService livreurService;
    private final ClientService clientService;
    private final ProduitService produitService;

    public LivraisonRestController(LivraisonService livraisonService,
                                   LivreurService livreurService,
                                   ClientService clientService,
                                   ProduitService produitService) {
        this.livraisonService = livraisonService;
        this.livreurService = livreurService;
        this.clientService = clientService;
        this.produitService = produitService;
    }

    @GetMapping
    public List<LivraisonDTO> getAll() {
        return livraisonService.getAllLivraisons().stream().map(l -> {
            LivraisonDTO dto = new LivraisonDTO();
            dto.setId(l.getId());
            dto.setDateLivraison(l.getDateLivraison());
            dto.setLivreurId(l.getLivreur().getId());
            dto.setClientId(l.getClient().getId());
            dto.setProduitIds(l.getProduits().stream().map(Produit::getId).collect(Collectors.toList()));
            return dto;
        }).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public LivraisonDTO getById(@PathVariable Long id) {
        return livraisonService.getLivraisonById(id).map(l -> {
            LivraisonDTO dto = new LivraisonDTO();
            dto.setId(l.getId());
            dto.setDateLivraison(l.getDateLivraison());
            dto.setLivreurId(l.getLivreur().getId());
            dto.setClientId(l.getClient().getId());
            dto.setProduitIds(l.getProduits().stream().map(Produit::getId).collect(Collectors.toList()));
            return dto;
        }).orElse(null);
    }

    @PostMapping
    public LivraisonDTO create(@RequestBody LivraisonDTO dto) {
        Livraison l = new Livraison();
        l.setDateLivraison(dto.getDateLivraison());
        Livreur livreur = livreurService.getLivreurById(dto.getLivreurId()).orElseThrow();
        Client client = clientService.getClientById(dto.getClientId()).orElseThrow();
        List<Produit> produits = dto.getProduitIds().stream()
                .map(id -> produitService.getProduitById(id).orElseThrow())
                .collect(Collectors.toList());

        l.setLivreur(livreur);
        l.setClient(client);
        l.setProduits(produits);

        Livraison saved = livraisonService.saveLivraison(l);
        dto.setId(saved.getId());
        return dto;
    }

    @PutMapping("/{id}")
    public LivraisonDTO update(@PathVariable Long id, @RequestBody LivraisonDTO dto) {
        Livraison l = livraisonService.getLivraisonById(id).orElseThrow();
        l.setDateLivraison(dto.getDateLivraison());
        l.setLivreur(livreurService.getLivreurById(dto.getLivreurId()).orElseThrow());
        l.setClient(clientService.getClientById(dto.getClientId()).orElseThrow());
        List<Produit> produits = dto.getProduitIds().stream()
                .map(pid -> produitService.getProduitById(pid).orElseThrow())
                .collect(Collectors.toList());
        l.setProduits(produits);

        livraisonService.saveLivraison(l);
        return dto;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        livraisonService.deleteLivraison(id);
    }
}
