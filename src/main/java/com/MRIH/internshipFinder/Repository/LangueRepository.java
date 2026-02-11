package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.Model.Langue;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface LangueRepository extends JpaRepository<Langue, Long> {
    void deleteByIdAndEtudiantId(Long langueId, Long etudiantId);
    @Modifying
    @Query("DELETE FROM Langue l WHERE l.id = :id AND l.etudiant.email = :email")
    int deleteByIdAndEtudiantEmail(@Param("id") Long id, @Param("email") String email);
    @Query("SELECT l FROM Langue l WHERE l.id = :id AND l.etudiant.email = :email")
    Optional<Langue> findByIdAndEtudiantEmail(@Param("id") Long id, @Param("email") String email);
}
