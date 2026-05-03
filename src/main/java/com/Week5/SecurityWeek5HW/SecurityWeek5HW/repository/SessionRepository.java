package com.Week5.SecurityWeek5HW.SecurityWeek5HW.repository;

import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.SessionEntity;
import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<SessionEntity,Long> {
    List<SessionEntity> findByUser(User user);

    Optional<SessionEntity> findByToken(String token);
}
