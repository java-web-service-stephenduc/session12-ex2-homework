package com.re.ex.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.re.ex.model.Course;

@Service
public class CourseService {

    private static final Logger log = LoggerFactory.getLogger(CourseService.class);
    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public List<Course> getAllCourses() {
        return courses;
    }

    public Optional<Course> getCourseById(Long id) {
        Optional<Course> result = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
        if (result.isEmpty()) {
            log.warn("Course not found with id: {}", id);
        }
        return result;
    }

    public Course createCourse(Course course) {
        course.setId(nextId++);
        courses.add(course);
        log.info("Course created successfully: id={}, name={}", course.getId(), course.getCourseName());
        return course;
    }

    public Optional<Course> updateCourse(Long id, Course courseDetails) {
        Optional<Course> existing = getCourseById(id);
        if (existing.isPresent()) {
            Course c = existing.get();
            c.setCourseName(courseDetails.getCourseName());
            c.setInstructor(courseDetails.getInstructor());
            c.setDurationHours(courseDetails.getDurationHours());
            c.setFee(courseDetails.getFee());
            log.info("Course updated successfully: id={}, name={}", id, courseDetails.getCourseName());
        }
        return existing;
    }

    public boolean deleteCourse(Long id) {
        Optional<Course> existing = getCourseById(id);
        if (existing.isPresent()) {
            courses.remove(existing.get());
            return true;
        }
        return false;
    }
}
