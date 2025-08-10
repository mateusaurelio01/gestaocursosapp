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
public class CreateStudentAuthUseCase {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String execute(AuthRequestDTO authRequestDTO){
        var user = userRepository.findByEmail(authRequestDTO.getEmail());
        if (user.get().getRole().equals("PROFESSOR")){
            throw new UsernameNotFoundException("Esta autenticação se refere a alunos");
        }
        if (user.isEmpty()){
            throw new UsernameNotFoundException("Usuário não encontrado");
        }

        var passwordmatches=passwordEncoder.matches(authRequestDTO.getPassword(), user.get().getPassword());
        if (!passwordmatches){
            throw new UsernameNotFoundException("Usuário não autorizado");
        }

        SecretKey keys= Keys.hmacShaKeyFor("curso_secret11curso_secret11curso_secret11curso_secret11".getBytes());

        var issuedAt= Instant.now();
        var expiresIn=issuedAt.plus(Duration.ofHours(2));
        var token = Jwts.builder()
                .expiration(Date.from(expiresIn))
                .issuedAt(Date.from(issuedAt))
                .subject(user.get().getId().toString())
                .issuer("gestao_cursos")
                .signWith(keys)
                .compact();
        return token;
    }
}
