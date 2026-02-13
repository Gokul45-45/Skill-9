package com.klu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.entity.Course;
import com.klu.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository repo;

    public Course addCourse(Course course) {
        return repo.save(course);
    }

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Course getCourseById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Course updateCourse(Long id, Course course) {
        Optional<Course> existing = repo.findById(id);

        if(existing.isPresent()) {
            Course c = existing.get();
            c.setTitle(course.getTitle());
            c.setDuration(course.getDuration());
            c.setFee(course.getFee());
            return repo.save(c);
        }
        return null;
    }

    public String deleteCourse(Long id) {
        if(repo.existsById(id)) {
            repo.deleteById(id);
            return "Course Deleted Successfully";
        }
        return "Course Not Found";
    }

    public List<Course> searchByTitle(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }
}
