package com.edutech.progressive.jwt;
import io.jsonwebtoken.Claims;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
 
import org.springframework.security.core.context.SecurityContextHolder;
 
import org.springframework.security.core.userdetails.UserDetails;
 
import org.springframework.security.core.userdetails.UserDetailsService;
 
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
 
import org.springframework.stereotype.Component;
 
import org.springframework.web.filter.OncePerRequestFilter;
import javax.servlet.FilterChain;
 
import javax.servlet.ServletException;
 
import javax.servlet.http.HttpServletRequest;
 
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@Component
 
public class JwtRequestFilter extends OncePerRequestFilter {
    private final UserDetailsService userDetailsService;
 
    private final JwtUtil jwtUtil;
    public JwtRequestFilter(
 
            UserDetailsService userDetailsService,
 
            JwtUtil jwtUtil) {
        this.userDetailsService = userDetailsService;
 
        this.jwtUtil = jwtUtil;
 
    }
    @Override
 
    protected void doFilterInternal(
 
            HttpServletRequest request,
 
            HttpServletResponse response,
 
            FilterChain filterChain)
 
            throws ServletException, IOException {
        String authorizationHeader =
 
                request.getHeader("Authorization");
        String token = null;
 
        String username = null;
        if (authorizationHeader != null
&& authorizationHeader.startsWith("Bearer ")) {
            token = authorizationHeader.substring(7);
            try {
 
                Claims claims = jwtUtil.extractAllClaims(token);
 
                username = claims.getSubject();
            } catch (Exception e) {
 
                SecurityContextHolder.clearContext();
 
            }
 
        }
        if (username != null
&& SecurityContextHolder.getContext()
 
                .getAuthentication() == null) {
            try {
 
                UserDetails userDetails =
 
                        userDetailsService.loadUserByUsername(username);
                if (jwtUtil.validateToken(token, userDetails)) {
                    UsernamePasswordAuthenticationToken authentication =
 
                            new UsernamePasswordAuthenticationToken(
 
                                    userDetails,
 
                                    null,
 
                                    userDetails.getAuthorities()
 
                            );
                    authentication.setDetails(
 
                            new WebAuthenticationDetailsSource()
 
                                    .buildDetails(request)
 
                    );
                    SecurityContextHolder.getContext()
 
                            .setAuthentication(authentication);
 
                }
            } catch (Exception e) {
 
                SecurityContextHolder.clearContext();
 
            }
 
        }
        filterChain.doFilter(request, response);
 
    }
 
}