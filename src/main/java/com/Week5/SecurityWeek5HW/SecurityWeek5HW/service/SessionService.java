package com.Week5.SecurityWeek5HW.SecurityWeek5HW.service;

import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.SessionEntity;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.User;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.repository.SessionRepository;
import jakarta.websocket.Session;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;

    private final int SESSION_LIMIT = 1;

    public void generateNewSession(User user, String token) {
        List<SessionEntity> userSession = sessionRepository.findByUser(user);

        if(userSession.size() == SESSION_LIMIT) {
            userSession.sort(Comparator.comparing(SessionEntity::getLastUserAt));
            SessionEntity lastRecentlyUsedSession = userSession.get(0);
            sessionRepository.delete(lastRecentlyUsedSession);
        }

        SessionEntity newSession = SessionEntity.builder()
                .user(user)
                .token(token)
                .build();
        sessionRepository.save(newSession);

    }


    public void validateSession(String token) {
        SessionEntity session= sessionRepository.findByToken(token)
                .orElseThrow(()-> new SessionAuthenticationException("Session not found "+ token));
        session.setLastUserAt(LocalDateTime.now());
        sessionRepository.save(session);

    }

}
