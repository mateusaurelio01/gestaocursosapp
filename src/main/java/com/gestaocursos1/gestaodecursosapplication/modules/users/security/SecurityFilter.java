package com.gestaocursos1.gestaodecursosapplication.modules.users.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
@Component
public class SecurityFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        System.out.println(header);
        SecretKey keys= Keys.hmacShaKeyFor("curso_secret11curso_secret11curso_secret11curso_secret11".getBytes());

        if (header != null){

            var token = header.replace("Bearer " , "");
            try {
                var resulttoken= Jwts.parser().verifyWith(keys).build().parseSignedClaims(token);
                var userId = resulttoken.getPayload().getSubject();
                System.out.println(resulttoken);
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(resulttoken.getPayload().getSubject(),
                        null , null);
                request.setAttribute("userId" , userId);
                SecurityContextHolder.getContext().setAuthentication(auth);
            }catch (Exception e){
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
        }



        filterChain.doFilter(request,response);
    }
}
