package com.dpc.mission_service.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Mission implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMission;
    private String reference_code ;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    private String logo ;
    private Boolean archived;
    private Long user_id;

    @Enumerated(EnumType.STRING)
    private StatusMission statusMission ;

    @OneToOne(mappedBy = "mission", cascade = CascadeType.ALL, orphanRemoval = true)
    private Descrip_mission descrip_mission;

    @OneToOne(mappedBy = "mission", cascade = CascadeType.ALL, orphanRemoval = true)
    private ProfilDemande profilDemande;


    @ManyToOne
    @JoinColumn(name = "ville_id")
    private Ville ville;

    @ManyToOne
    @JoinColumn(name = "pays_id")
    private Pays pays;


    @JsonIgnore
    @OneToMany(mappedBy = "mission", cascade = CascadeType.ALL)
    private Set<Candidature> candidatures;
}
