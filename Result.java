class Result {
    private int resultId;
    private Student student;
    private Course course;
    private int marks;
    private String grade;

    public Result(int resultId, Student student, Course course,
                  int marks, String grade) {
        this.resultId = resultId;
        this.student = student;
        this.course = course;
        this.marks = marks;
        this.grade = grade;
    }

    void displayResult() {
        System.out.println("Result ID: " + resultId);
        System.out.println("Student: " + student.getName());
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}