package com.MRIH.internshipFinder.security;

import com.MRIH.internshipFinder.Service.EtudiantService;
import com.MRIH.internshipFinder.Service.RecruteurService;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Arrays;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final String[] PUBLIC_ENDPOINTS = {"/api/auth/login", "/api/auth/register", "/api/recruteur/**"};

    private final JwtService jwtService;
    private final EtudiantService etudiantService;
    private final RecruteurService recruteurService;

    public JwtAuthenticationFilter(JwtService jwtService,
                                   EtudiantService etudiantService,
                                   RecruteurService recruteurService) {
        this.jwtService = jwtService;
        this.etudiantService = etudiantService;
        this.recruteurService = recruteurService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Bypass pour les endpoints publics
        if (shouldNotFilter(request)) {
            filterChain.doFilter(request, response);
            return;
        }

        final String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            sendError(response, "Missing or invalid Authorization header", HttpStatus.UNAUTHORIZED);
            return;
        }

        try {
            final String jwt = authHeader.substring(7);
            final String userEmail = jwtService.extractUsername(jwt);

            if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = determineUserDetails(request, userEmail);

                if (userDetails != null && jwtService.validateToken(jwt, userDetails)) {
                    setAuthentication(request, userDetails);
                }
            }
            filterChain.doFilter(request, response);

        } catch (ExpiredJwtException ex) {
            sendError(response, "Token expired", HttpStatus.UNAUTHORIZED);
        } catch (Exception ex) {
            logger.error("Authentication error", ex);
            sendError(response, "Authentication failed", HttpStatus.FORBIDDEN);
        }
    }



    private UserDetails determineUserDetails(HttpServletRequest request, String userEmail) {
        if (request.getRequestURI().startsWith("/api/recruteur")) {
            return recruteurService.loadUserByUsername(userEmail);
        }
        return etudiantService.loadUserByUsername(userEmail);
    }

    private void setAuthentication(HttpServletRequest request, UserDetails userDetails) {
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authToken);
    }

    private void sendError(HttpServletResponse response, String message, HttpStatus status) throws IOException {
        response.setContentType("application/json");
        response.setStatus(status.value());
        response.getWriter().write(String.format("{\"error\":\"%s\",\"message\":\"%s\"}",
                status.getReasonPhrase(), message));
    }
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return Arrays.asList(
                "/api/auth/login",
                "/api/auth/register",
                "/api/auth/search/domaine",
                "/api/auth/etudiant",
                "/api/auth/email",
                "/api/recruteur",
                "/email",
                "/email/validate-reset-token",
                "/email/reset-password/",
                "/email/forgot-password"
        ).stream().anyMatch(path -> request.getRequestURI().startsWith(path));
    }

}