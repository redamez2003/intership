package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.Model.Competence;
import com.MRIH.internshipFinder.Model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompetenceRepository extends JpaRepository<Competence, Long> {
    void deleteByIdAndEtudiantId(Long competenceId, Long etudiantId);
}
