package com.elearning.livo.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imgUrl;
    private String nom;
    private String description;   // ✔ keep this
    private Double prix;

    @ManyToMany(mappedBy = "produits")
    private List<Livraison> livraisons;
}
