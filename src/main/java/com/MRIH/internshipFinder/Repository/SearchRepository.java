package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Search;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SearchRepository  extends JpaRepository<Search, Long> {
    List<Search> findByEtudiant(Etudiant etudiant);

}
