package com.MRIH.internshipFinder.DTO.Request;

import com.MRIH.internshipFinder.Model.Offre;

import java.time.LocalDateTime;

public class FavoriteWithOfferDTO {
    private Long favoriteId;
    private LocalDateTime dateAdd;
    private Offre offre;

    // Constructors
    public FavoriteWithOfferDTO() {}

    public FavoriteWithOfferDTO(Long favoriteId, LocalDateTime dateAdd, Offre offre) {
        this.favoriteId = favoriteId;
        this.dateAdd = dateAdd;
        this.offre = offre;
    }

    // Getters and Setters
    public Long getFavoriteId() { return favoriteId; }
    public void setFavoriteId(Long favoriteId) { this.favoriteId = favoriteId; }
    public LocalDateTime getDateAdd() { return dateAdd; }
    public void setDateAdd(LocalDateTime dateAdd) { this.dateAdd = dateAdd; }
    public Offre getOffre() { return offre; }
    public void setOffre(Offre offre) { this.offre = offre; }
}
