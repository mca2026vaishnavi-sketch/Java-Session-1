public class Main {
    public static void main(String[] args) {

        Student student = new Student(
            2666,
            "Vaishnavi Sharma",
            "vaishnavi@gmail.com",
            "9876543210",
            "03-05-2005"
        );

        Teacher teacher = new Teacher(
            101,
            "Rahul Sharma",
            "9876501234",
            "Computer Science"
        );

        Course course = new Course(
            201,
            "Object Oriented Programming",
            4,
            teacher
        );

        Enrollment enrollment = new Enrollment(
            student,
            course,
            "Semester 1"
        );

        Result result = new Result(
            301,
            student,
            course,
            85,
            "A"
        );

        System.out.println("----- STUDENT -----");
        student.displayStudent();

        System.out.println("\n----- TEACHER -----");
        teacher.displayTeacher();

        System.out.println("\n----- COURSE -----");
        course.displayCourse();

        System.out.println("\n----- ENROLLMENT -----");
        enrollment.displayEnrollment();

        System.out.println("\n----- RESULT -----");
        result.displayResult();

       
        Person person1 = student;
        Person person2 = teacher;

        person1.displayRole();
        person2.displayRole();
    }
}