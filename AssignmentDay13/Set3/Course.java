package AssignmentDay13.Set3;

import java.util.*;

class Course {

    private String courseCode;
    private String courseName;
    public Course(String courseCode, String courseName) {

        if (courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException("Course code cannot be empty");
        }

        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }

        this.courseCode = courseCode.strip();
        this.courseName = courseName.strip();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Course)) {
        return false;
        }

        Course other = (Course) obj;
        return courseCode.equals(other.courseCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseCode);
    }

    @Override
    public String toString() {
        return courseCode + " - " + courseName;
    }
}