package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.Model.Recruteur;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface RecruteurRepo extends JpaRepository<Recruteur,Long> {

    Optional<Recruteur> findByEmail(String Email);
    boolean existsByEmail(String email);
}
