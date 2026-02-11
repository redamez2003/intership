package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.Model.Experience;
import com.MRIH.internshipFinder.Model.Langue;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    void deleteByIdAndEtudiantId(Long experienceId, Long etudiantId);
    @Modifying
    @Query("DELETE FROM Experience E WHERE E.id = :id AND E.etudiant.email = :email")
    int deleteByIdAndEtudiantEmail(@Param("id") Long id, @Param("email") String email);
    // Dans ExperienceRepository.java
    @Query(value = """
    SELECT e.* FROM experience e 
    JOIN etudiant et ON e.etudiant_id = et.id 
    WHERE e.id = :id AND et.email = :email""",
            nativeQuery = true)
    Optional<Experience> findByIdAndEtudiantEmail(@Param("id") Long id, @Param("email") String email);
}
