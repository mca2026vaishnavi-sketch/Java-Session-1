class Course {
    private int courseId;
    private String courseName;
    private int credits;
    private Teacher teacher;

    public Course(int courseId, String courseName, int credits,
                  Teacher teacher) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.teacher = teacher;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    void displayCourse() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Credits: " + credits);
        System.out.println("Teacher: " + teacher.getName());
    }
}