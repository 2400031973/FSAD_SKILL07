package com.skill7.controller;

import com.skill7.entity.Course;
import com.skill7.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// Task 3 & 4: REST endpoints using @PostMapping, @PutMapping,
//             @DeleteMapping, @GetMapping with ResponseEntity
@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // ── POST /courses  ──────────────────────────────────
    // Add a new course → 201 CREATED or 400 BAD_REQUEST
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {
        try {
            if (course.getTitle() == null || course.getTitle().isBlank()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Error: Title must not be empty.");
            }
            Course saved = courseService.addCourse(course);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(saved);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    // ── GET /courses  ───────────────────────────────────
    // Get all courses → 200 OK
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        return ResponseEntity.ok(courses);
    }

    // ── GET /courses/{id}  ──────────────────────────────
    // Get course by ID → 200 OK or 404 NOT_FOUND
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        Optional<Course> course = courseService.getCourseById(id);
        if (course.isPresent()) {
            return ResponseEntity.ok(course.get());
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: Course with ID " + id + " not found.");
    }

    // ── PUT /courses/{id}  ──────────────────────────────
    // Update course → 200 OK or 404 NOT_FOUND
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id,
                                          @RequestBody Course updatedCourse) {
        try {
            Optional<Course> result = courseService.updateCourse(id, updatedCourse);
            if (result.isPresent()) {
                return ResponseEntity.ok(result.get());
            }
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Error: Course with ID " + id + " not found.");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    // ── DELETE /courses/{id}  ───────────────────────────
    // Delete course → 200 OK or 404 NOT_FOUND
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        boolean deleted = courseService.deleteCourse(id);
        if (deleted) {
            return ResponseEntity.ok("Course with ID " + id + " deleted successfully.");
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Error: Course with ID " + id + " not found.");
    }

    // ── GET /courses/search/{title}  ────────────────────
    // Task 5: Search by title → 200 OK or 404 NOT_FOUND
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title) {
        List<Course> results = courseService.searchByTitle(title);
        if (results.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No courses found with title containing: " + title);
        }
        return ResponseEntity.ok(results);
    }
}
