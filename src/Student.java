public class Student {
    private String studentId;
    private String name;
    private String department;
    private int points;

    // Constructor
    public Student(String studentId, String name, String department) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.points = 0;
    }

    // Points methods
    public void addPoints(int p) { points += p; }
    public int getPoints() { return points; }

    // Display info
    public void displayInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Points: " + points);
        System.out.println("---------------------------");
    }

    // ===== CSV Methods =====
    public String toCSV() {
        return studentId + "," + name + "," + department + "," + points;
    }

    public static Student fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        Student s = new Student(parts[0], parts[1], parts[2]);
        s.points = Integer.parseInt(parts[3]);
        return s;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
}