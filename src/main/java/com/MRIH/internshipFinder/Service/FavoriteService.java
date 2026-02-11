package com.MRIH.internshipFinder.Service;
import com.MRIH.internshipFinder.Model.Favorite;
import com.MRIH.internshipFinder.Repository.FavoriteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FavoriteService {
    private final FavoriteRepository favoriteRepository;

    @Autowired
    public FavoriteService(FavoriteRepository favoriteRepository) {
        this.favoriteRepository = favoriteRepository;
    }

    public Favorite addFavorite(Favorite favorite) {
        return favoriteRepository.save(favorite);
    }

    public List<Favorite> getAllFavorites() {
        return favoriteRepository.findAll();
    }

    public List<Favorite> getFavoritesByEtudiantId(Long etudiantId) {
        return favoriteRepository.findByEtudiantId(etudiantId);
    }

    public Optional<Favorite> getFavoriteById(Long id) {
        return favoriteRepository.findById(id);
    }

    public void deleteFavorite(Long id) {
        favoriteRepository.deleteById(id);
    }


}
