package com.airtribe.learntrack.service;
import java.util.ArrayList;
import java.util.List;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getAllCourses() {
        return courses;
    }

   public Course findCourseById(int id) throws EntityNotFoundException {
    for (Course c : courses) {
        if (c.getId() == id) {
            return c;
        }
    }
    throw new EntityNotFoundException("Course with ID " + id + " not found.");
}
    
    public void deleteCourse(int id) throws Exception {
        Course c = findCourseById(id);
        c.setActive(false);
    }

}