package com.dpc.cv_service.Entites;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Experience implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long id_experience;
    private String entreprise;
    @Temporal(TemporalType.DATE)
    private LocalDate dateDebut;
    @Temporal(TemporalType.DATE)
    private LocalDate dateFin;
    private String poste;
    private String nomProjet;
    private String client;
    private String equipe;
    private String description;

    @Column(columnDefinition = "TEXT")
    private String travailRealise;
    private String environnement;

    @ManyToOne
    @JsonIgnore
    private Cv cv;
}


