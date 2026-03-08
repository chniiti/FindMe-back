package com.dpc.mission_service.Repository;

import com.dpc.mission_service.model.Candidature;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CandidatureRepository extends JpaRepository<Candidature, Long> {
    List<Candidature> findByCandidatId(Long candidatId);

    @Query("SELECT c FROM Candidature c WHERE c.mission.user_id = :UserId")
    List<Candidature> findCandidaturesWhereUserIdMatchesMission(@Param("UserId") Long UserId);

    List<Candidature> findByCandidatIdAndMission_IdMission(Long candidatId, Long missionId);
}

