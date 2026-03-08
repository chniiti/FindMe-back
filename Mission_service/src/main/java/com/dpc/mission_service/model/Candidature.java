package com.dpc.mission_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Candidature implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCandidature;
    private Long candidatId;
    private String IdDocumentCv;
    @Enumerated(EnumType.STRING)
    private StatusCandidature statutCandidature = StatusCandidature.ENCOURS;

    @ManyToOne
    @JoinColumn(name = "mission_id ", referencedColumnName = "idMission")
    private Mission mission;
}
