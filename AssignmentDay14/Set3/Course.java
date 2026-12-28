package AssignmentDay14.Set3;

class Course {

    private String courseName;
    private int capacity;

    public Course(String courseName, int capacity) {

        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException("Course name required");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.courseName = courseName.strip();
        this.capacity = capacity;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return courseName;
    }
}