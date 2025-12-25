package com.elearning.livo.controllers;

import com.elearning.livo.entities.Livreur;
import com.elearning.livo.services.LivreurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("admin/livreurs")
public class LivreurController {

    private final LivreurService livreurService;

    public LivreurController(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @GetMapping
    public String listLivreurs(Model model) {
        model.addAttribute("livreurs", livreurService.getAllLivreurs());
        return "livreurs/list";
    }

    @GetMapping("/form")
    public String addForm(Model model) {
        model.addAttribute("livreur", new Livreur());
        return "livreurs/form";
    }

    @GetMapping("/form/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Livreur livreur = livreurService.getLivreurById(id).orElseThrow();
        model.addAttribute("livreur", livreur);
        return "livreurs/form";
    }

    @PostMapping("/save")
    public String saveLivreur(@ModelAttribute Livreur livreur) {
        livreurService.saveLivreur(livreur);
        return "redirect:/admin/livreurs";  // ✅ Fixed
    }

    @GetMapping("/delete/{id}")
    public String deleteLivreur(@PathVariable Long id) {
        livreurService.deleteLivreur(id);
        return "redirect:/admin/livreurs";  // ✅ Fixed
    }
}
