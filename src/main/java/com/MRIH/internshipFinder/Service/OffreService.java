package com.MRIH.internshipFinder.Service;

import com.MRIH.internshipFinder.Model.Offre;
import com.MRIH.internshipFinder.Repository.OffreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OffreService {

    @Autowired
    private OffreRepository offreRepository;

    public List<Offre> getAllOffres() {
        return offreRepository.findAll();
    }

    public Optional<Offre> getOffreById(Long id) {
        return offreRepository.findById(id);
    }

    public Offre createOffre(Offre offre) {
        return offreRepository.save(offre);
    }

    public Offre updateOffre(Long id, Offre updatedOffre) {
        return offreRepository.findById(id).map(offre -> {
            offre.setOriginalId(updatedOffre.getOriginalId());
            offre.setTitle(updatedOffre.getTitle());
            offre.setEntreprise(updatedOffre.getEntreprise());
            offre.setLocation(updatedOffre.getLocation());
            offre.setNomberofapplicants(updatedOffre.getNomberofapplicants());
            offre.setTime(updatedOffre.getTime());
            offre.setDescription(updatedOffre.getDescription());
            offre.setNiveauHiérarchique(updatedOffre.getNiveauHiérarchique());
            offre.setTypeDemploi(updatedOffre.getTypeDemploi());
            offre.setFonction(updatedOffre.getFonction());
            offre.setSecteurs(updatedOffre.getSecteurs());
            offre.setJoblink(updatedOffre.getJoblink());
            return offreRepository.save(offre);
        }).orElseThrow(() -> new RuntimeException("Offre non trouvée"));
    }

    public void deleteOffre(Long id) {
        if (!offreRepository.existsById(id)) {
            throw new RuntimeException("Offre non trouvée");
        }
        offreRepository.deleteById(id);
    }
}
