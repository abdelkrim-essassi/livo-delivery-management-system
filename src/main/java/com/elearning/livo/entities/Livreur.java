package com.elearning.livo.entities;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
public class Livreur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String Prenom;
    private String telephone;
    private String vehicule;
}
