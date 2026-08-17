class Student extends Person {
    private int studentId;
    private String email;
    private String dateOfBirth;

    public Student(int studentId, String name, String email,
                   String phone, String dateOfBirth) {
        super(name, phone);
        this.studentId = studentId;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getEmail() {
        return email;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    @Override
    void displayRole() {
        System.out.println("Role: Student");
    }

    void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + getName());
        System.out.println("Email: " + email);
        System.out.println("Phone: " + getPhone());
        System.out.println("Date of Birth: " + dateOfBirth);
    }
}