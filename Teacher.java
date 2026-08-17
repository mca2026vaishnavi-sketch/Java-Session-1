class Teacher extends Person {
    private int facultyId;
    private String department;

    public Teacher(int facultyId, String name, String phone,
                   String department) {
        super(name, phone);
        this.facultyId = facultyId;
        this.department = department;
    }

    public int getFacultyId() {
        return facultyId;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    void displayRole() {
        System.out.println("Role: Teacher");
    }

    void displayTeacher() {
        System.out.println("Faculty ID: " + facultyId);
        System.out.println("Teacher Name: " + getName());
        System.out.println("Phone: " + getPhone());
        System.out.println("Department: " + department);
    }
}