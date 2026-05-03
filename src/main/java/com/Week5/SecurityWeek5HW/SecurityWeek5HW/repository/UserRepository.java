package com.Week5.SecurityWeek5HW.SecurityWeek5HW.repository;

import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
}
