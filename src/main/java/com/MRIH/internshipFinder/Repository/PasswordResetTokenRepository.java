package com.MRIH.internshipFinder.Repository;

import com.MRIH.internshipFinder.Model.Experience;
import com.MRIH.internshipFinder.Model.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    PasswordResetToken findByToken(String token);

    void deleteByToken(String token);
}
