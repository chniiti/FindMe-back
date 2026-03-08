package com.dpc.mission_service.Services;

import com.dpc.mission_service.Repository.MissionRepository;
import com.dpc.mission_service.feign.UserClient;
import com.dpc.mission_service.model.Mission;
import com.dpc.mission_service.model.TypeContrat;
import com.dpc.mission_service.util.PythonScriptExecutor;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.AllArgsConstructor;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class MissionService implements IMissionService {
    private MissionRepository missionRepository ;

    private final UserClient userClient;
    private final ObjectMapper objectMapper;

    @Override
    public Mission creer(Mission mission) {

        return missionRepository.save(mission);
    }
    @Override
    public Mission modifier(Long id, Mission mission) {
        Mission existing = missionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mission non trouvée !"));

        existing.setReference_code(mission.getReference_code());
        existing.setLogo(mission.getLogo());
        existing.setArchived(mission.getArchived());
        existing.setStatusMission(mission.getStatusMission());
        existing.setCreatedAt(mission.getCreatedAt());

        // Mise à jour de descrip_mission
        if (existing.getDescrip_mission() != null && mission.getDescrip_mission() != null) {
            var desc = existing.getDescrip_mission();
            var newDesc = mission.getDescrip_mission();

            desc.setAvantages(newDesc.getAvantages());
            desc.setDate_debut(newDesc.getDate_debut());
            desc.setDate_fin(newDesc.getDate_fin());
            desc.setDescription(newDesc.getDescription());
            desc.setFutures_taches(newDesc.getFutures_taches());
            desc.setIsRemote(newDesc.getIsRemote());
            desc.setLangue(newDesc.getLangue());
            desc.setMission_name(newDesc.getMission_name());
            desc.setNbre_recruteurs(newDesc.getNbre_recruteurs());
            desc.setPoste(newDesc.getPoste());
            desc.setSalaire(newDesc.getSalaire());
            desc.setStatut(newDesc.getStatut());
            desc.setTypeContrat(newDesc.getTypeContrat());
        }

        //  Mise à jour de profilDemande
        if (existing.getProfilDemande() != null && mission.getProfilDemande() != null) {
            var profil = existing.getProfilDemande();
            var newProfil = mission.getProfilDemande();

            profil.setExigences(newProfil.getExigences());
            profil.setAnnees_experiences(newProfil.getAnnees_experiences());
        }

        //  Mise à jour de ville si besoin
        if (mission.getVille() != null) {
            existing.setVille(mission.getVille());
        }

        return missionRepository.save(existing);
    }

    public List<Mission> getAllMissions() {
        return missionRepository.findAll();
    }

    @Override
    public Optional<Mission> getMissionByIdMission(Long idMission) {
        return missionRepository.findById(idMission);
    }


    @Override
    public List<Mission> getMissionsForUser(Long userId) {
        var user = userClient.getUserById(userId);
        String rawTarget = user.getTargetmarket();
        String normalizedTarget;
        if (rawTarget != null) {
            normalizedTarget = switch (rawTarget.trim().toLowerCase()) {
                case "francais" -> "france";
                case "tunisien" -> "tunisie";
                default -> rawTarget.toLowerCase();
            };
        } else {
            normalizedTarget = "";
        }
        List<TypeContrat> contratsAutorises = List.of(
                TypeContrat.CDI,
                TypeContrat.CDD,
                TypeContrat.ALTERNANCE
        );

        return missionRepository.findByTargetMarketAndContractType(normalizedTarget, contratsAutorises);
    }
    @Override
    public List<Mission> getMissionsForFreelancer(Long userId) {
        var user = userClient.getUserById(userId);
        String rawTarget = user.getTargetmarket();
        String normalizedTarget;
        if (rawTarget != null) {
            normalizedTarget = switch (rawTarget.trim().toLowerCase()) {
                case "francais" -> "france";
                case "tunisien" -> "tunisie";
                default -> rawTarget.toLowerCase();
            };
        } else {
            normalizedTarget = "";
        }
        List<TypeContrat> contratsAutorises = List.of(
                TypeContrat.FREELANCE,
                TypeContrat.MISSION_CDI
        );

        return missionRepository.findByTargetMarketAndContractType(normalizedTarget, contratsAutorises);
    }


//    public List<Mission> getAllActiveMissions() {
//        return missionRepository.findByStatusMissionNotAndArchivedFalse("CLOSED");
//    }
//
//    public Map<String, Object> matchMissionsForProfile(Long userId) {
//        // Fetch CV from User Service via Feign Client
//        Map<String, Object> cvData = userClient.getUserById(userId);
//
//        // Fetch active missions
//        List<Mission> missions = getAllActiveMissions();
//
//        // Convert missions to JSON-compatible format
//        List<Map<String, Object>> missionsData = missions.stream().map(mission -> {
//            Map<String, Object> missionMap = new HashMap<>();
//            missionMap.put("idMission", mission.getIdMission());
//            missionMap.put("statusMission", mission.getStatusMission().toString());
//            missionMap.put("archived", mission.getArchived());
//            if (mission.getDescrip_mission() != null) {
//                Map<String, Object> descMap = new HashMap<>();
//                descMap.put("mission_name", mission.getDescrip_mission().getMission_name());
//                descMap.put("poste", mission.getDescrip_mission().getPoste());
//                descMap.put("competencesRequises", mission.getDescrip_mission().getCompetencesRequises());
//                descMap.put("langue", mission.getDescrip_mission().getLangue() != null ? mission.getDescrip_mission().getLangue().toString() : null);
//                descMap.put("isRemote", mission.getDescrip_mission().getIsRemote());
//                missionMap.put("descrip_mission", descMap);
//            }
//            if (mission.getProfilDemande() != null) {
//                Map<String, Object> profilMap = new HashMap<>();
//                profilMap.put("annees_experiences", mission.getProfilDemande().getAnnees_experiences());
//                profilMap.put("exigences", mission.getProfilDemande().getExigences());
//                missionMap.put("profilDemande", profilMap);
//            }
//            if (mission.getVille() != null) {
//                Map<String, Object> villeMap = new HashMap<>();
//                villeMap.put("nomdeville", mission.getVille().getNomdeville());
//                missionMap.put("ville", villeMap);
//            }
//            if (mission.getPays() != null) {
//                Map<String, Object> paysMap = new HashMap<>();
//                paysMap.put("nom", mission.getPays().getNom());
//                missionMap.put("pays", paysMap);
//            }
//            return missionMap;
//        }).collect(Collectors.toList());
//
//        try {
//            return PythonScriptExecutor.executeMatchingScript(cvData, missionsData);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to match missions: " + e.getMessage());
//        }
//    }




}
