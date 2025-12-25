package com.elearning.livo.controllers;


import com.elearning.livo.entities.Produit;
import com.elearning.livo.services.ProduitService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/produits")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping({"", "/"})
    public String listProduits(Model model) {
        model.addAttribute("produits", produitService.getAllProduits());
        return "produits/list";
    }

    @GetMapping("/form")
    public String addForm(Model model) {
        model.addAttribute("produit", new Produit());
        return "produits/form";
    }

    @GetMapping("/form/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Produit produit = produitService.getProduitById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        model.addAttribute("produit", produit);
        return "produits/form";
    }

    @PostMapping("/save")
    public String saveProduit(@ModelAttribute Produit produit) {
        produitService.saveProduit(produit);
        return "redirect:/admin/produits";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
        return "redirect:/admin/produits";
    }
}
