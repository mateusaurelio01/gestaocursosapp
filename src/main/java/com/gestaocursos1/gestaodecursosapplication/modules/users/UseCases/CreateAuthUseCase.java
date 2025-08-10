package com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases;

import com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs.AuthRequestDTO;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Service
public class CreateAuthUseCase {
    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;
    public String execute(AuthRequestDTO authRequestDTO){
        var user = userRepository.findByEmail(authRequestDTO.getEmail());


        if (user.isEmpty()){
            throw new UsernameNotFoundException("E-mail não encontrado");
        }

        var passwordmatches = passwordEncoder.matches(authRequestDTO.getPassword(), user.get().getPassword());
        if (!passwordmatches){
            throw new UsernameNotFoundException("Senha não confere");

        }

        var issuedAt = Instant.now();
        var expiresIn=issuedAt.plus(Duration.ofHours(2));

        SecretKey keys= Keys.hmacShaKeyFor("curso_secret11curso_secret11curso_secret11curso_secret11".getBytes());

        var token = Jwts.builder()
                .subject(user.get().getId().toString())
                .issuer("gestao_cursos")
                .issuedAt(Date.from(issuedAt))
                .expiration(Date.from(expiresIn))
                .signWith(keys)
                .compact();
        return token;

    }
}
