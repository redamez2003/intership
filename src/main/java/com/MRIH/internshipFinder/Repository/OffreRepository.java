package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.Model.Offre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OffreRepository extends JpaRepository<Offre, Long> {



}