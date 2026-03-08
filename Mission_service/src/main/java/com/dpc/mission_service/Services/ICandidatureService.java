package com.dpc.mission_service.Services;
import com.dpc.mission_service.model.Candidature;

import java.util.List;

public interface ICandidatureService {
    Candidature creerCandidature(Long userId, Long missionId, String urlLettreMotivation);
    List<Candidature> getAllCandidatures();
    void deleteCandidature(Long idCandidature);
}
