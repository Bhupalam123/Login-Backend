package com.example.demo.config;

import java.io.IOException;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.service.usersService;
import com.example.demo.utility.jwtUtil;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter{

    @Autowired
    private jwtUtil jwtutil;

    @Autowired
    private usersService usersService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
                // TODO Auto-generated method stub
                
                String token = getTokenFromRequest(request);
                
                token = token.substring(7);
                if (token == null ) {
                     filterChain.doFilter(request, response);
                    //return; // 👈 IMPORTANT
                }
                
                if( StringUtils.isNotEmpty(token) && SecurityContextHolder.getContext().getAuthentication() == null  ){
                    String email = jwtutil.getEmailFromToken(token);
                    
                    UserDetails user = usersService.loadUserByUsername(email);
                    UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    try {
    UserDetails userDetails = usersService.loadUserByUsername(email);
    UsernamePasswordAuthenticationToken auth =
            new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities());

    SecurityContextHolder.getContext().setAuthentication(auth);
} catch (UsernameNotFoundException ex) {
    // Ignore → treat request as unauthenticated
}

                    
                }
                filterChain.doFilter(request, response);  
                    
                    
            //throw new UnsupportedOperationException("Unimplemented method 'doFilterInternal'");
        
    }

    @Override
    public boolean shouldNotFilter(HttpServletRequest request){
        String path = request.getRequestURI();
        ArrayList<String> paths = new ArrayList<>();
        paths.add("/greet");
        paths.add("/register");
        paths.add("/auth/login");
        return paths.contains(path);
    }

    public String getTokenFromRequest(HttpServletRequest request){
        String token = request.getHeader("Authorisation");
        return token;
    }

}
