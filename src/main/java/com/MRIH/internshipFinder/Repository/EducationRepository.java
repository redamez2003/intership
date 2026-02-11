package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.Model.Education;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface EducationRepository extends JpaRepository<Education, Long> {
    @Query("SELECT e FROM Education e JOIN FETCH e.etudiant et WHERE e.id = :id AND et.email = :email")
    Optional<Education> findByIdAndEtudiantEmail(@Param("id") Long id, @Param("email") String email);

    @Modifying
    @Query("DELETE FROM Education E WHERE E.id = :id AND E.etudiant.email = :email")
    int deleteByIdAndEtudiantEmail(@Param("id") Long id, @Param("email") String email);
}
