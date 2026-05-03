package com.Week5.SecurityWeek5HW.SecurityWeek5HW.repository;

import com.Week5.SecurityWeek5HW.SecurityWeek5HW.entity.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<PostEntity,Long> {

}
