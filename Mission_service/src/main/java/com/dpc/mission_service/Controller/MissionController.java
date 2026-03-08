package com.dpc.mission_service.Controller;

import com.dpc.mission_service.Repository.VilleRepository;
import com.dpc.mission_service.Services.IMissionService;
import com.dpc.mission_service.Services.MissionService;
import com.dpc.mission_service.model.Mission;
import com.dpc.mission_service.model.Ville;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/missions")
@AllArgsConstructor
public class MissionController {
    private final IMissionService iMissionService;
    private final VilleRepository villeRepository;
    private final MissionService missionService;

    @PostMapping("/create/{userId}")
    public ResponseEntity<Mission> create(@RequestBody Mission mission, @PathVariable Long userId) {
        mission.setUser_id(userId);

        if (mission.getVille() != null && mission.getVille().getIdVille() != null) {
            Ville villeFromDb = villeRepository.findById(mission.getVille().getIdVille())
                    .orElseThrow(() -> new RuntimeException("Ville non trouvée"));
            mission.setVille(villeFromDb);
        }
        Mission savedMission = iMissionService.creer(mission);
        if (mission.getDescrip_mission() != null) {
            mission.getDescrip_mission().setMission(savedMission);
        }
        if (mission.getProfilDemande() != null) {
            mission.getProfilDemande().setMission(savedMission);
        }

        savedMission = iMissionService.creer(savedMission);

        return ResponseEntity.ok(savedMission);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Mission> update(@PathVariable Long id, @RequestBody Mission mission) {
        Mission updated = iMissionService.modifier(id, mission);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/mission/all")
    public List<Mission> getAllMissions() {
        return iMissionService.getAllMissions();
    }

    @GetMapping("/mission/getMissionId/{missionId}")
    public ResponseEntity<Mission> getMissionId(@PathVariable Long missionId) {
        Optional<Mission> mission = iMissionService.getMissionByIdMission(missionId);
        if (mission.isPresent()) {
            return ResponseEntity.ok(mission.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
//getoffresbyfiltrespourlescandidats
    @GetMapping("/mission/for-user/{userId}")
    public ResponseEntity<List<Mission>> getMissionsForUser(@PathVariable Long userId) {
        List<Mission> missions = iMissionService.getMissionsForUser(userId);
        return ResponseEntity.ok(missions);
    }

    @GetMapping("/mission/for-freelancer/{userId}")
    public ResponseEntity<List<Mission>> getMissionsForFreelancer(@PathVariable Long userId) {
        List<Mission> missions = iMissionService.getMissionsForFreelancer(userId);
        return ResponseEntity.ok(missions);
    }

//    @GetMapping("/active")
//    public List<Mission> getAllActiveMissions() {
//        return missionService.getAllActiveMissions();
//    }
//
//    @GetMapping("/match/{userId}")
//    public Map<String, Object> matchMissionsForProfile(@PathVariable Long userId) {
//        return missionService.matchMissionsForProfile(userId);
//    }

}
