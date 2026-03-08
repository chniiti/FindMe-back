package com.dpc.mission_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Descrip_mission implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDescriptionMission;
    private String mission_name;
    private String avantages;
    private String description ;
    @ElementCollection
    private List<String> competencesRequises = new ArrayList<>();
    private Date date_debut ;
    private Date date_fin ;
    private String poste ;
    @Enumerated(EnumType.STRING)
    private Langue langue ;

    private String futures_taches ;

    private int nbre_recruteurs ;

    private Float salaire ;
    private Boolean isRemote ;

    @Enumerated(EnumType.STRING)
    private Statut statut ;

    @Enumerated(EnumType.STRING)
    private TypeContrat typeContrat ;
    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "idMission", referencedColumnName = "idMission") // Assurez-vous que la clé étrangère correspond à la clé primaire de Mission
    private Mission mission;
}
