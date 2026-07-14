package com.rikkei.security;

import com.rikkei.exception.JwtAuthenticationException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Value("${jwt.secret}")
    private String secretKey;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {

            String token = authorizationHeader.substring(7);

            try {

                Claims claims = Jwts.parser()
                        .setSigningKey(secretKey)
                        .parseClaimsJws(token)
                        .getBody();

                String username = claims.getSubject();

                if (username != null
                        && SecurityContextHolder.getContext().getAuthentication() == null) {

                    /*
                     * TODO:
                     *
                     * Load UserDetails
                     *
                     * Tạo UsernamePasswordAuthenticationToken
                     *
                     * SecurityContextHolder.getContext()
                     *                      .setAuthentication(authentication);
                     */

                }

            } catch (JwtException exception) {

                throw new JwtAuthenticationException(
                        "Invalid or expired JWT token.",
                        exception
                );

            }

        }

        filterChain.doFilter(request, response);
    }
}