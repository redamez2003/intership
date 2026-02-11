package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.DTO.Request.EtudiantDTO;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Favorite;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByEtudiantId(Long etudiantId);
    List<Favorite> findByEtudiant(Etudiant etudiant);
    @Query("SELECT f.id as favoriteId, f.dateAdd as dateAdd, " +
            "o.id as offreId, o.title as title, o.entreprise as entreprise " +
            "FROM Favorite f JOIN f.offre o WHERE f.etudiant = :etudiant")
    List<Favorite> findFavoritesWithOffers(@Param("etudiant") Etudiant etudiant);

}
