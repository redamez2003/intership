package com.MRIH.internshipFinder.Service;

import com.MRIH.internshipFinder.DTO.Request.EtudiantDTO;
import com.MRIH.internshipFinder.Model.Competence;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Search;
import com.MRIH.internshipFinder.Repository.SearchRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SearchService {
    private  final SearchRepository sr;
    @PersistenceContext
    private EntityManager entityManager;
    public SearchService(SearchRepository sr) {
        this.sr = sr;
    }

    public Search performSearch(String query, Etudiant etudiant) {
        Search search = new Search();
        search.setQuery(query);
        search.setEtudiant(etudiant);
        search.setDate(LocalDate.now());
        sr.save(search);

        return search;
    }

    public List<Search> getSearchHistory(Etudiant etudiant) {
        return sr.findByEtudiant(etudiant);
    }

    public void deleteSearch(Long searchId) {
        sr.deleteById(searchId);
    }
    // RecruteurService.java
    public List<Etudiant> searchStudents(
            List<String> competences,
            String ville,
            String niveauEtude,
            Integer anneesExperienceMin,
            String domaine) {

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Etudiant> query = cb.createQuery(Etudiant.class);
        Root<Etudiant> root = query.from(Etudiant.class);

        List<Predicate> predicates = new ArrayList<>();

        if (competences != null && !competences.isEmpty()) {
            Join<Etudiant, Competence> competenceJoin = root.join("competences");
            predicates.add(competenceJoin.get("libelle").in(competences));
        }

        if (ville != null && !ville.isEmpty()) {
            predicates.add(cb.equal(root.get("ville"), ville));
        }

        if (niveauEtude != null && !niveauEtude.isEmpty()) {
            predicates.add(cb.equal(root.get("niveau"), niveauEtude));
        }

        if (domaine != null && !domaine.isEmpty()) {
            predicates.add(cb.equal(root.get("domaine"), domaine));
        }

        if (anneesExperienceMin != null && anneesExperienceMin > 0) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("anneesExperience"), anneesExperienceMin));
        }

        query.where(predicates.toArray(new Predicate[0]));
        return entityManager.createQuery(query).getResultList();
    }

}
