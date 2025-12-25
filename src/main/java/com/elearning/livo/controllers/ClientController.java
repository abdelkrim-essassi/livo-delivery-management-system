package com.elearning.livo.controllers;

import com.elearning.livo.entities.Client;
import com.elearning.livo.services.ClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("admin/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public String listClients(Model model) {
        model.addAttribute("clients", clientService.getAllClients());
        return "clients/list";
    }

    @GetMapping("/form")
    public String addForm(Model model) {
        model.addAttribute("client", new Client());
        return "clients/form";
    }

    @GetMapping("/form/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Client client = clientService.getClientById(id).orElseThrow();
        model.addAttribute("client", client);
        return "clients/form";
    }

    @PostMapping("/save")
    public String saveClient(@ModelAttribute Client client) {
        clientService.saveClient(client);
        return "redirect:/admin/clients";
    }

    @GetMapping("/delete/{id}")
    public String deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
        return "redirect:admin/clients";
    }
}
