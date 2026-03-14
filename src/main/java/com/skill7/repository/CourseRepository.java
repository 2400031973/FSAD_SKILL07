package com.skill7.repository;

import com.skill7.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Task 5: Search by title (case-insensitive, partial match)
    List<Course> findByTitleContainingIgnoreCase(String title);
}
