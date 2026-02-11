package com.MRIH.internshipFinder.Service;

import com.MRIH.internshipFinder.DTO.Response.RecruteurLoginResponse;
import com.MRIH.internshipFinder.Mapper.LoginRecruteurMapper;
import com.MRIH.internshipFinder.Model.Recruteur;
import com.MRIH.internshipFinder.Repository.RecruteurRepo;
import com.MRIH.internshipFinder.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RecruteurService implements UserDetailsService {

    private final RecruteurRepo recruteurRepo;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // Injection par constructeur (bonne pratique)
    public RecruteurService(RecruteurRepo recruteurRepo) {
        this.recruteurRepo = recruteurRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return recruteurRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Aucun recruteur trouvé avec l'email: " + email));
    }
    public Recruteur inscrire(Recruteur rec){
        if (recruteurRepo.existsByEmail(rec.getEmail())) {
            throw new RuntimeException("L'email est déjà utilisé !");
        }
        return recruteurRepo.save(rec);
    }
    public void deleteRec(Long id){
        if(!recruteurRepo.existsById(id)){
            throw new RuntimeException("recruteur non trouvé");
        }
        recruteurRepo.deleteById(id);
    }
   /* public RecruteurLoginResponse login(String email, String password){
        Optional<Recruteur> recOpt = recruteurRepo.findByEmail(email);
        String token = jwtService.generateTokenr(recOpt);

        if(recOpt.isPresent()){
        Recruteur rec = recOpt.get();
        if (passwordEncoder.matches(password,rec.getPassword())) {
            return LoginRecruteurMapper.toResponse(rec);
        } else {
            throw new RuntimeException("Mot de passe incorrect");
        }
    } else {
        throw new RuntimeException("Recruteur non trouvé avec l'email : " + email);
    }

    }*/
   /*public RecruteurLoginResponse login(String email, String password) {
       Optional<Recruteur> recOpt = recruteurRepo.findByEmail(email);

       if (recOpt.isPresent()) {
           Recruteur rec = recOpt.get();
           if (passwordEncoder.matches(password, rec.getPassword())) {
               String token = jwtService.generateTokenr(recOpt);
               System.out.println("token est "+token);
               return new RecruteurLoginResponse(rec, token); // Return full response with token
           } else {
               return new RecruteurLoginResponse("Mot de passe incorrect", false);
           }
       } else {
           return new RecruteurLoginResponse("Recruteur non trouvé avec l'email: " + email, false);
       }
   }*/


}
