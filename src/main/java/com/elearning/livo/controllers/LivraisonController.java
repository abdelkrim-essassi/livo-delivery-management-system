package com.elearning.livo.controllers;

import com.elearning.livo.entities.Client;
import com.elearning.livo.entities.Livraison;
import com.elearning.livo.entities.Livreur;
import com.elearning.livo.entities.Produit;
import com.elearning.livo.services.ClientService;
import com.elearning.livo.services.LivraisonService;
import com.elearning.livo.services.LivreurService;
import com.elearning.livo.services.ProduitService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("admin/livraisons")
public class LivraisonController {

    private final LivraisonService livraisonService;
    private final LivreurService livreurService;
    private final ClientService clientService;
    private final ProduitService produitService;

    public LivraisonController(LivraisonService livraisonService,
                               LivreurService livreurService,
                               ClientService clientService,
                               ProduitService produitService) {
        this.livraisonService = livraisonService;
        this.livreurService = livreurService;
        this.clientService = clientService;
        this.produitService = produitService;
    }

    // List all livraisons
    @GetMapping
    public String listLivraisons(Model model) {
        model.addAttribute("livraisons", livraisonService.getAllLivraisons());
        return "livraisons/list";
    }

    // Show form for adding a new livraison
    @GetMapping("/form")
    public String addForm(Model model) {
        model.addAttribute("livraison", new Livraison());
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("livreurs", livreurService.getAllLivreurs());
        model.addAttribute("produits", produitService.getAllProduits());
        return "livraisons/form";
    }

    // Show form for editing an existing livraison
    @GetMapping("/form/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Livraison livraison = livraisonService.getLivraisonById(id)
                .orElseThrow(() -> new RuntimeException("Livraison not found"));
        model.addAttribute("livraison", livraison);
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("livreurs", livreurService.getAllLivreurs());
        model.addAttribute("produits", produitService.getAllProduits());
        return "livraisons/form";
    }

    // Save or update livraison
    @PostMapping("/save")
    public String saveLivraison(@ModelAttribute Livraison livraison) {
        // The produits will come as a list of IDs from the form
        // We need to fetch the actual Produit entities
        if (livraison.getProduits() != null && !livraison.getProduits().isEmpty()) {
            List<Produit> produits = livraison.getProduits().stream()
                    .map(p -> produitService.getProduitById(p.getId())
                            .orElseThrow(() -> new RuntimeException("Produit not found: " + p.getId())))
                    .toList();
            livraison.setProduits(produits);
        }

        livraisonService.saveLivraison(livraison);
        return "redirect:/admin/livraisons";
    }

    // Delete livraison
    @GetMapping("/delete/{id}")
    public String deleteLivraison(@PathVariable Long id) {
        livraisonService.deleteLivraison(id);
        return "redirect:/admin/livraisons";
    }
}
