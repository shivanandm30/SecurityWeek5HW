package com.Week5.SecurityWeek5HW.SecurityWeek5HW.service;

import com.Week5.SecurityWeek5HW.SecurityWeek5HW.dto.LoginDto;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final SessionService sessionService;

    public String login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                loginDto.getEmail(), loginDto.getPassword()));
        if (authentication.isAuthenticated()) {
            User user = (User) authentication.getPrincipal();
            String token = jwtService.generateToken(user);
            sessionService.generateNewSession(user, token);
            return token;

        }
        return "Not Logged in";
    }
}
