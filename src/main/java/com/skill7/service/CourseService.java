package com.skill7.service;

import com.skill7.entity.Course;
import com.skill7.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Task 2: Service layer performing full CRUD operations
@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // ── CREATE ──────────────────────────────────────────
    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    // ── READ ALL ────────────────────────────────────────
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // ── READ BY ID ──────────────────────────────────────
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    // ── UPDATE ──────────────────────────────────────────
    public Optional<Course> updateCourse(Long id, Course updatedCourse) {
        return courseRepository.findById(id).map(existing -> {
            existing.setTitle(updatedCourse.getTitle());
            existing.setDuration(updatedCourse.getDuration());
            existing.setFee(updatedCourse.getFee());
            return courseRepository.save(existing);
        });
    }

    // ── DELETE ──────────────────────────────────────────
    public boolean deleteCourse(Long id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // ── SEARCH BY TITLE ─────────────────────────────────
    // Task 5: /courses/search/{title}
    public List<Course> searchByTitle(String title) {
        return courseRepository.findByTitleContainingIgnoreCase(title);
    }
}
