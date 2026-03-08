package com.dpc.mission_service.Services;
import com.dpc.mission_service.Repository.CandidatureRepository;
import com.dpc.mission_service.Repository.MissionRepository;
import com.dpc.mission_service.feign.UserClient;
import com.dpc.mission_service.model.Candidature;
import com.dpc.mission_service.model.Mission;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CandidatureService implements ICandidatureService{
    private final UserClient userClient;
    @Autowired
    private CandidatureRepository candidatureRepository;

    @Autowired
    private MissionRepository missionRepository;

    public Candidature creerCandidature(Long candidatId, Long missionId, String IdDocumentCv) {
        Mission mission = missionRepository.findById(missionId)
                .orElseThrow(() -> new RuntimeException("Mission not found with ID: " + missionId));

        Candidature candidature = new Candidature();
        candidature.setCandidatId(candidatId);
        candidature.setMission(mission);
        candidature.setIdDocumentCv(IdDocumentCv);


        return candidatureRepository.save(candidature);
    }
    public List<Candidature> getAllCandidatures() {
        return candidatureRepository.findAll();
    }
    public List<Candidature> getCandidaturesByUserId(Long candidatId) {
        return candidatureRepository.findByCandidatId(candidatId);
    }
    public List<Candidature> findCandidaturesWhereUserIdMatchesMission(Long UserId) {
        return candidatureRepository.findCandidaturesWhereUserIdMatchesMission(UserId);
    }


    public void deleteCandidature(Long idCandidature) {
        if (!candidatureRepository.existsById(idCandidature)) {
            throw new RuntimeException("Candidature not found with ID: " + idCandidature);
        }
        candidatureRepository.deleteById(idCandidature);
    }

    public List<Candidature> getCandidatureByCandidateAndMission(Long candidatId, Long missionId) {
        return candidatureRepository.findByCandidatIdAndMission_IdMission(candidatId, missionId);
    }
}
