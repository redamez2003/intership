package com.MRIH.internshipFinder.Service;
import com.MRIH.internshipFinder.exceptions.*;
import com.MRIH.internshipFinder.DTO.Request.*;
import com.MRIH.internshipFinder.DTO.Response.LoginResponse;
import com.MRIH.internshipFinder.Model.*;
import com.MRIH.internshipFinder.Repository.*;
//import com.MRIH.internshipFinder.security.JwtService;
import com.MRIH.internshipFinder.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service

public class EtudiantService implements UserDetailsService {
    @Autowired
    private EtudiantRepo etudiantRepository;
    private final String uploadDir = "uploads/";
    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    //public Etudiant inscrireEtudiant(RegisterRequest requestDTO) {
    //return etudiantRepository.save(etudiant);
    public EtudiantService(EtudiantRepo etudiantRepository,
                           PasswordEncoder passwordEncoder,
                           JwtService jwtService, CompetenceRepository competenceRepository, ExperienceRepository experienceRepository, LangueRepository langueRepository, EducationRepository educationRepository) {
        this.etudiantRepository = etudiantRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.competenceRepository = competenceRepository;
        this.experienceRepository = experienceRepository;
        this.langueRepository = langueRepository;
        this.educationRepository = educationRepository;
    }

    @Transactional
    public Etudiant inscrireEtudiant(RegisterRequest dto) {
        if (etudiantRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("L'email est déjà utilisé !");
        }

        Etudiant etudiant = new Etudiant(dto.getFullName(), dto.getEmail(), dto.getPassword());

        List<Competence> competences = dto.getCompetences().stream()
                .map(c -> new Competence(c.getLibelle(), etudiant))
                .collect(Collectors.toList());
        etudiant.setCompetences(competences);
        System.out.println(competences);

       /*List<Experience> experiences = dto.getExperiences().stream()
               .map(e -> new Experience(e.getEntreprise(), e.getTitre(), e.getDateDebut(), e.getDateFin(), e.getDescription(), etudiant))
               .collect(Collectors.toList());
       etudiant.setExperiences(experiences);*/
        List<Experience> experiences = dto.getExperiences().stream()
                .map(e -> {
                    boolean estEnCours = "En cours".equalsIgnoreCase(e.getDateFin());

                    String dateFin = estEnCours ?
                            LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) :
                            e.getDateFin();

                    this.validateDate(e.getDateDebut(), "Date de début");
                    if (!estEnCours) {
                        this.validateDate(dateFin, "Date de fin");
                    }

                    return new Experience(
                            e.getEntreprise(),
                            e.getTitre(),
                            e.getDateDebut(),
                            dateFin,
                            e.getDescription(),
                            etudiant
                    );
                })
                .collect(Collectors.toList());
        etudiant.setExperiences(experiences);

        List<Langue> langues = dto.getLangues().stream()
                .map(e -> new Langue(e.getLangue(), e.getNiveau(), etudiant))
                .collect(Collectors.toList());
        etudiant.setLangues(langues);

        /*List<Education> educations = dto.getEducation().stream()
                .map(e -> new Education(e.getEtablissement(), e.getDiplome(), e.getSpecialisation(), e.getDate_de_diplomation(), etudiant))
                .collect(Collectors.toList());
        etudiant.setEducation(educations);*/
        List<Education> educations = dto.getEducation().stream()
                .map(e -> {

                    boolean estEnCours = "En cours".equalsIgnoreCase(e.getDate_de_diplomation());


                    String dateDiplomation = estEnCours ?
                            null :  // ou "0000-00-00" selon votre préférence
                            e.getDate_de_diplomation();


                    if (!estEnCours && dateDiplomation != null && !dateDiplomation.isEmpty()) {
                        try {
                            LocalDate.parse(dateDiplomation, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                        } catch (DateTimeParseException ex) {
                            throw new RuntimeException("Format de date de diplomation invalide. Utilisez le format yyyy-MM-dd");
                        }
                    }

                    return new Education(
                            e.getEtablissement(),
                            e.getDiplome(),
                            e.getSpecialisation(),
                            dateDiplomation,
                            etudiant
                    );
                })
                .collect(Collectors.toList());
        etudiant.setEducation(educations);


        etudiant.setVille(dto.getVille());
        //etudiant.setPassword(dto.getPassword());
        etudiant.setPassword(passwordEncoder.encode(dto.getPassword()));

        etudiant.setDateN(dto.getDateN());
        etudiant.setDomaine(dto.getDomaine());
        etudiant.setImg_url(dto.getPhoto());
        etudiant.setSexe(dto.getSexe());
        etudiant.setDateN(dto.getDateN());
        etudiant.setDateinsc(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        etudiant.setNationalite(dto.getNationalite());
        etudiant.setNumeroDeTelephone(dto.getTel());
        return etudiantRepository.save(etudiant);
    }

    //}
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return etudiantRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Etudiant not found with email: " + email));
    }

    public Etudiant updateEtudiant(UpdateEtudiantRequest updateRequest, MultipartFile file) throws IOException {
        Etudiant etudiant = etudiantRepository.findByEmail(updateRequest.getEmail())
                .orElseThrow(() -> new NullPointerException("Utilisateur non trouvé"));

        if (updateRequest.getVille() != null) etudiant.setVille(updateRequest.getVille());
        if (updateRequest.getDomaine() != null) etudiant.setDomaine(updateRequest.getDomaine());
        if (updateRequest.getNationalite() != null) etudiant.setNationalite(updateRequest.getNationalite());
        if (updateRequest.getTel() != null) etudiant.setNumeroDeTelephone(updateRequest.getTel());
        if (updateRequest.getEmail() != null) etudiant.setEmail(updateRequest.getEmail());

        if (file != null && !file.isEmpty()) {
            String fileName = storeFile(file);
            etudiant.setImg_url(fileName);
        }

        return etudiantRepository.save(etudiant);
    }


    @Transactional
    public Map<String, Object> updateUser(String currentEmail, UpdateUserRequest updateRequest) {
        Etudiant etudiant = etudiantRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        boolean emailChanged = false;

        // Mise à jour de l'email
        if (updateRequest.getEmail() != null && !updateRequest.getEmail().isEmpty()) {
            if (!updateRequest.getEmail().equals(updateRequest.getConfirmEmail())) {
                throw new RuntimeException("Les emails ne correspondent pas");
            }
            etudiant.setEmail(updateRequest.getEmail());
            emailChanged = true;
        }

        // Mise à jour du mot de passe
        if (updateRequest.getNewPassword() != null && !updateRequest.getNewPassword().isEmpty()) {
            if (!updateRequest.getNewPassword().equals(updateRequest.getConfirmPassword())) {
                throw new RuntimeException("Les mots de passe ne correspondent pas");
            }
            etudiant.setPassword(passwordEncoder.encode(updateRequest.getNewPassword()));
        }

        Etudiant updatedEtudiant = etudiantRepository.save(etudiant);

        Map<String, Object> response = new HashMap<>();
        response.put("etudiant", updatedEtudiant);

        if (emailChanged) {
            String newToken = jwtService.generateToken(updatedEtudiant);
            response.put("newToken", newToken);
        }

        return response;
    }

    private String storeFile(MultipartFile file) throws IOException {
        String contentType = file.getContentType();
        if (!"image/jpeg".equals(contentType) && !"image/png".equals(contentType)) {
            throw new IllegalArgumentException("Format d'image non supporté");
        }

        Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = System.currentTimeMillis() + "_" + StringUtils.cleanPath(file.getOriginalFilename());
        Path targetLocation = uploadPath.resolve(fileName).normalize();

        file.transferTo(targetLocation);
        return targetLocation.toString();
    }

    public Etudiant findEtudiantByEmail(String email) {
        return etudiantRepository.findByEmail(email).orElse(null);
    }

    public Etudiant saveEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    public void deleteEtudiant(long id) {
        if (!etudiantRepository.existsById(id)) {
            throw new RuntimeException("Étudiant introuvable avec l'ID : " + id);
        }
        etudiantRepository.deleteById(id);
    }
    @Transactional
    public boolean updatePassword(String email, String newPassword) {
        Etudiant etudiant = etudiantRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        if (etudiant != null) {
            String encodedPassword = passwordEncoder.encode(newPassword);
            etudiant.setPassword(encodedPassword);
            etudiantRepository.save(etudiant);
            return true;
        } else {
            return false;
        }
    }
    public LoginResponse loginEtudiant(String email, String password) {
        Etudiant etudiant = etudiantRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'email : " + email));

        // Utilisez passwordEncoder au lieu de equals()
        if (!passwordEncoder.matches(password, etudiant.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }

        String token = jwtService.generateToken(etudiant);

        // Vérifiez que le token est bien généré
        if (token == null || token.isEmpty()) {
            throw new RuntimeException("Erreur lors de la génération du token");
        }

        return new LoginResponse(
                etudiant.getId(),
                etudiant.getEmail(),
                etudiant.getNomComplet(),
                token
        );
    }

    @Transactional
    public Etudiant findEtudiantById(long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    private final CompetenceRepository competenceRepository;
    private final ExperienceRepository experienceRepository;
    private final LangueRepository langueRepository;
    private final EducationRepository educationRepository;

    @Transactional(readOnly = true)
    public Etudiant getEtudiantById(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Étudiant non trouvé avec l'ID: " + id));
    }

    @Transactional
    public Etudiant addCompetence(Long id, CompetenceRequest request) {
        Etudiant etudiant = getEtudiantById(id);
        Competence competence = new Competence();
        competence.setLibelle(request.getLibelle());
        competence.setEtudiant(etudiant);
        competenceRepository.save(competence);
        return etudiant;
    }

    @Transactional
    public void removeCompetence(Long etudiantId, Long competenceId) {
        competenceRepository.deleteByIdAndEtudiantId(competenceId, etudiantId);
    }

    @Transactional
    public Etudiant addExperience(Long id, ExperienceDTO request) {
        Etudiant etudiant = getEtudiantById(id);
        Experience experience = new Experience();
        experience.setTitre(request.getTitre());
        experience.setEntreprise(request.getEntreprise());
        experience.setDateDebut(request.getDateDebut());
        experience.setDateFin(request.getDateFin());
        experience.setDescription(request.getDescription());
        experience.setEtudiant(etudiant);
        experienceRepository.save(experience);
        return etudiant;
    }

    @Transactional
    public Etudiant addeducation(Long id, EducationDTO request) {
        Etudiant etudiant = getEtudiantById(id);
        Education ed = new Education();
        ed.setDate_de_diplomation(request.getDate_de_diplomation());
        ed.setDiplome(request.getDiplome());
        ed.setEtablissement(request.getEtablissement());
        ed.setSpecialisation(request.getSpecialisation());

        ed.setEtudiant(etudiant);
        educationRepository.save(ed);
        return etudiant;
    }

    @Transactional
    public void removeExperience(Long etudiantId, Long experienceId) {
        experienceRepository.deleteByIdAndEtudiantId(experienceId, etudiantId);
    }

    @Transactional
    public Etudiant addLangue(Long id, LangueDTO request) {
        Etudiant etudiant = getEtudiantById(id);
        Langue langue = new Langue();
        langue.setLibelle(request.getLangue());
        langue.setNiveau(request.getNiveau());
        langue.setEtudiant(etudiant);
        langueRepository.save(langue);
        return etudiant;
    }

    @Transactional
    public void removeLangue(Long etudiantId, Long langueId) {
        langueRepository.deleteByIdAndEtudiantId(langueId, etudiantId);
    }
    @Transactional
    public void deleteLangueSecurely(Long langueId, String email) {
        int deleted = langueRepository.deleteByIdAndEtudiantEmail(langueId, email);

        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Langue non trouvée ou non autorisée");
        }
    }
    @Transactional
    public void deleteExperienceSecurely(Long expId, String email) {
        int deleted = experienceRepository.deleteByIdAndEtudiantEmail(expId, email);

        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Langue non trouvée ou non autorisée");
        }
    }
    @Transactional
    public void deleteEducationSecurely(Long edId, String email) {
        int deleted = educationRepository.deleteByIdAndEtudiantEmail(edId, email);

        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Langue non trouvée ou non autorisée");
        }
    }

    private void validateDate(String date, String fieldName) {
        if (date == null || date.isEmpty()) {
            throw new RuntimeException(fieldName + " ne peut pas être vide");
        }

        try {
            LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (DateTimeParseException ex) {
            throw new RuntimeException(fieldName + " invalide. Format attendu: yyyy-MM-dd");
        }
    }
    @Transactional
    public LangueDTOF updateNiveauLangue(Long langueId, String nouveauNiveau, String emailEtudiant) {
        // 1. Vérification de l'existence et des permissions
        Langue langue = langueRepository.findByIdAndEtudiantEmail(langueId, emailEtudiant)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Langue non trouvée ou non autorisée"
                ));

        // 2. Mise à jour
        langue.setNiveau(nouveauNiveau);
        Langue saved = langueRepository.save(langue);

        // 3. Mapping vers DTO
        return new LangueDTOF(saved.getId(), saved.getLibelle(), saved.getNiveau());
    }
    @Transactional
    public ExperienceDTOF updateExperience(Long experienceId, String emailEtudiant,
                                           String entreprise, String titre,
                                           String dateDebut, String dateFin,
                                           String description) {



        Experience exp = experienceRepository.findByIdAndEtudiantEmail(experienceId, emailEtudiant)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Exp non trouvée ou non autorisée"
                ));


        exp.setTitre(titre);
        exp.setEntreprise(entreprise);
        exp.setDateDebut(dateDebut);
        exp.setDateFin(dateFin);
        exp.setDescription(description);

        Experience saved = experienceRepository.save(exp);



        return new ExperienceDTOF(saved.getId(), saved.getEntreprise(),
                saved.getTitre(), saved.getTitre(),
                saved.getDateDebut(), saved.getDateFin());
    }
    @Transactional
    public EducationDTOF updateEducation(Long educationId, String emailEtudiant,
                                         String etablissement, String diplome,
                                         String specialisation, String dateDiplomation) {

        Education edu = educationRepository.findByIdAndEtudiantEmail(educationId, emailEtudiant)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Formation non trouvée ou non autorisée"
                ));

        edu.setEtablissement(etablissement);
        edu.setDiplome(diplome);
        edu.setSpecialisation(specialisation);
        edu.setDate_de_diplomation(dateDiplomation);

        Education saved = educationRepository.save(edu);

        return new EducationDTOF(
                saved.getId(),
                saved.getEtablissement(),
                saved.getDiplome(),
                saved.getSpecialisation(),
                saved.getDate_de_diplomation()
        );
    }
    @Transactional
    public EducationDTOF addEducation(Long studentId, String emailEtudiant,
                                      String etablissement, String diplome,
                                      String specialisation, String dateDiplomation) {

        // Fetch the actual Etudiant entity instead of DTO
        Etudiant etudiant = etudiantRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Étudiant non trouvé"
                ));

        // Verify the email matches (security check)
        if (!etudiant.getEmail().equals(emailEtudiant)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Action non autorisée"
            );
        }


        Education newEducation = new Education();
        newEducation.setEtablissement(etablissement);
        newEducation.setDiplome(diplome);
        newEducation.setSpecialisation(specialisation);
        newEducation.setDate_de_diplomation(dateDiplomation);
        newEducation.setEtudiant(etudiant);

        Education saved = educationRepository.save(newEducation);

        return new EducationDTOF(
                saved.getId(),
                saved.getEtablissement(),
                saved.getDiplome(),
                saved.getSpecialisation(),
                saved.getDate_de_diplomation()
        );
    }
    public boolean userExists(String email) {
        return etudiantRepository.findByEmail(email).isPresent();
    }
    public List<Etudiant> findAllEtudiants() {
        return etudiantRepository.findAll();
    }

    public List<Etudiant> searchByDomaine(String domaine) {
        return etudiantRepository.findByDomaineContainingIgnoreCase(domaine);
    }
}
