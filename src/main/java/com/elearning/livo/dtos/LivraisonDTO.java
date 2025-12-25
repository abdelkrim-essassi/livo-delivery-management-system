package com.elearning.livo.dtos;

import java.time.LocalDate;
import java.util.List;

public class LivraisonDTO {
    private Long id;
    private LocalDate dateLivraison;
    private String status;
    private Double montant;
    private String adresseLivraison;

    private Long livreurId;          // reference to Livreur
    private Long clientId;           // reference to Client
    private List<Long> produitIds;   // references to Produit

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateLivraison() { return dateLivraison; }
    public void setDateLivraison(LocalDate dateLivraison) { this.dateLivraison = dateLivraison; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getMontant() { return montant; }
    public void setMontant(Double montant) { this.montant = montant; }

    public String getAdresseLivraison() { return adresseLivraison; }
    public void setAdresseLivraison(String adresseLivraison) { this.adresseLivraison = adresseLivraison; }

    public Long getLivreurId() { return livreurId; }
    public void setLivreurId(Long livreurId) { this.livreurId = livreurId; }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public List<Long> getProduitIds() { return produitIds; }
    public void setProduitIds(List<Long> produitIds) { this.produitIds = produitIds; }
}
