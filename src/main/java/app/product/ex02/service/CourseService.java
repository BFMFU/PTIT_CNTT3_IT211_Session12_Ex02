package app.product.ex02.service;

import app.product.ex02.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CourseService {
    private List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public Optional<Course> getCourseById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Course createCourse(Course course) {
        course.setId(nextId++);
        courses.add(course);
        log.info("Course created successfully: ID={}, Name={}, Instructor={}", 
                course.getId(), course.getCourseName(), course.getInstructor());
        return course;
    }

    public Course updateCourse(Long id, Course courseDetails) {
        Optional<Course> optionalCourse = getCourseById(id);

        if (optionalCourse.isEmpty()) {
            log.warn("Course not found with ID: {}", id);
            return null;
        }

        Course course = optionalCourse.get();
        if (courseDetails.getCourseName() != null) {
            course.setCourseName(courseDetails.getCourseName());
        }
        if (courseDetails.getInstructor() != null) {
            course.setInstructor(courseDetails.getInstructor());
        }
        if (courseDetails.getDurationHours() != null) {
            course.setDurationHours(courseDetails.getDurationHours());
        }
        if (courseDetails.getFee() != null) {
            course.setFee(courseDetails.getFee());
        }

        log.info("Course updated successfully: ID={}, Name={}, Instructor={}", 
                course.getId(), course.getCourseName(), course.getInstructor());
        return course;
    }

    public boolean deleteCourse(Long id) {
        Optional<Course> optionalCourse = getCourseById(id);

        if (optionalCourse.isEmpty()) {
            log.warn("Course not found with ID: {}", id);
            return false;
        }

        courses.remove(optionalCourse.get());
        log.info("Course deleted successfully: ID={}", id);
        return true;
    }
}

