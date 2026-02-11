package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.DTO.Request.EtudiantDTOF;
import com.MRIH.internshipFinder.Model.Etudiant;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface EtudiantRepo extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByEmail(String email);

    boolean existsByEmail(String email);
    @Query("SELECT e FROM Etudiant e WHERE e.id = :id AND e.email = :email")
    Optional<Etudiant> findByIdAndEmail(@Param("id") Long id, @Param("email") String email);

    List<Etudiant> findByDomaine(String domaine);

    List<Etudiant> findByDomaineContainingIgnoreCase(String domaine);

    @Query("SELECT e FROM Etudiant e WHERE LOWER(e.domaine) LIKE LOWER(concat('%', :domaine, '%'))")
    List<Etudiant> searchByDomaine(@Param("domaine") String domaine);
}
