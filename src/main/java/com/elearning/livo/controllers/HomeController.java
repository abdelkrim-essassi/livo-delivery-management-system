package com.elearning.livo.controllers;

import com.elearning.livo.repositories.ProduitRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    private final ProduitRepository produitRepository;

    public HomeController(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("produits", produitRepository.findAll());
        return "home";
    }
}
