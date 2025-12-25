package com.elearning.livo.rest;

import com.elearning.livo.dtos.ClientDTO;
import com.elearning.livo.entities.Client;
import com.elearning.livo.services.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clients")
public class ClientRestController {

    private final ClientService clientService;

    public ClientRestController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public List<ClientDTO> getAll() {
        return clientService.getAllClients().stream().map(c -> {
            ClientDTO dto = new ClientDTO();
            dto.setId(c.getId());
            dto.setNom(c.getNom());
            dto.setPrenom(c.getPrenom());
            dto.setEmail(c.getEmail());
            dto.setTelephone(c.getTelephone()); // fixed here
            return dto;
        }).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ClientDTO getById(@PathVariable Long id) {
        return clientService.getClientById(id).map(c -> {
            ClientDTO dto = new ClientDTO();
            dto.setId(c.getId());
            dto.setNom(c.getNom());
            dto.setPrenom(c.getPrenom());
            dto.setEmail(c.getEmail());
            dto.setTelephone(c.getTelephone());
            return dto;
        }).orElse(null);
    }

    @PostMapping
    public ClientDTO create(@RequestBody ClientDTO dto) {
        Client c = new Client();
        c.setNom(dto.getNom());
        c.setPrenom(dto.getPrenom());
        c.setEmail(dto.getEmail());
        c.setTelephone(dto.getTelephone());
        Client saved = clientService.saveClient(c);
        dto.setId(saved.getId());
        return dto;
    }

    @PutMapping("/{id}")
    public ClientDTO update(@PathVariable Long id, @RequestBody ClientDTO dto) {
        Client c = clientService.getClientById(id).orElseThrow();
        c.setNom(dto.getNom());
        c.setPrenom(dto.getPrenom());
        c.setEmail(dto.getEmail());
        c.setTelephone(dto.getTelephone());
        clientService.saveClient(c);
        return dto;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        clientService.deleteClient(id);
    }
}
