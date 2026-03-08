package com.dpc.mission_service.Repository;

import com.dpc.mission_service.model.Mission;
import com.dpc.mission_service.model.TypeContrat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MissionRepository extends JpaRepository<Mission,Long> {
    @Query("SELECT m FROM Mission m " +
            "WHERE m.pays.nom = :countryName " +
            "OR m.ville.pays.nom = :countryName")
    List<Mission> findMissionsByCountryName(@Param("countryName") String countryName);


    @Query("""
SELECT m FROM Mission m
WHERE 
  (LOWER(m.pays.nom) = LOWER(:target) OR LOWER(m.ville.pays.nom) = LOWER(:target))
  AND m.descrip_mission.typeContrat IN :contrats
""")
    List<Mission> findByTargetMarketAndContractType(
            @Param("target") String target,
            @Param("contrats") List<TypeContrat> contrats
    );


//    List<Mission> findByStatusMissionNotAndArchivedFalse(String status);



}
