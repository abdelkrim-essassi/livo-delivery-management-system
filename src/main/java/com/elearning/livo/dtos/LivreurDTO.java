package com.elearning.livo.dtos;


public class LivreurDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
    private String vehicule;

    // Optionally, you can include number of deliveries or list of livraison IDs
    // private List<Long> livraisonIds;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getVehicule() { return vehicule; }
    public void setVehicule(String vehicule) { this.vehicule = vehicule; }
}
