import java.io.*;
import java.util.ArrayList;

public class Tracker {
    private ArrayList<Student> students;
    private ArrayList<Club> clubs;
    private ArrayList<Activity> activities;

    // Constructor
    public Tracker() {
        students = new ArrayList<>();
        clubs = new ArrayList<>();
        activities = new ArrayList<>();
    }

    // ===================== Add Entities =====================
    public void addStudent(String id, String name, String department) {
        Student s = new Student(id, name, department);
        students.add(s);
    }

    public void addClub(String id, String name) {
        Club c = new Club(id, name);
        clubs.add(c);
    }

    public void addActivity(String activityId, String clubId, String name, String date, int points) {
        Activity a = new Activity(activityId, clubId, name, date, points);
        activities.add(a);
    }

    // ===================== Assign & Participation =====================
    public void assignStudentToClub(String studentId, String clubId) {
        Student student = findStudentById(studentId);
        Club club = findClubById(clubId);
        if (student != null && club != null) {
            club.addMember(studentId);
        } else {
            System.out.println("Error: Student or Club not found!");
        }
    }

    public void recordParticipation(String activityId, String studentId) {
        Activity activity = findActivityById(activityId);
        if (activity != null) {
            activity.addParticipant(studentId);         // record participation
            awardPoints(studentId, activity.getPoints()); // award points automatically
        } else {
            System.out.println("Error: Activity not found!");
        }
    }

    private void awardPoints(String studentId, int points) {
        Student s = findStudentById(studentId);
        if (s != null) s.addPoints(points);
    }

    // ===================== Show Data =====================
    public void showStudents() {
        System.out.println("\n--- Students ---");
        for (Student s : students) s.displayInfo();
    }

    public void showClubs() {
        System.out.println("\n--- Clubs ---");
        for (Club c : clubs) c.displayInfo();
    }

    public void showActivities() {
        System.out.println("\n--- Activities ---");
        for (Activity a : activities) a.displayInfo();
    }

    public void showLeaderboard() {
        System.out.println("\n--- Leaderboard (by Points) ---");

        // Bubble sort descending by points
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = 0; j < students.size() - i - 1; j++) {
                if (students.get(j).getPoints() < students.get(j + 1).getPoints()) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }

        for (Student s : students) {
            System.out.println(s.getName() + " (" + s.getStudentId() + ") - Points: " + s.getPoints());
        }
    }

    // ===================== CSV Save/Load =====================
    public void saveData() {
        saveListToCSV("students.csv", students);
        saveListToCSV("clubs.csv", clubs);
        saveListToCSV("activities.csv", activities);
    }

    public void loadData() {
        students = loadStudents("students.csv");
        clubs = loadClubs("clubs.csv");
        activities = loadActivities("activities.csv");
    }

    private <T> void saveListToCSV(String filename, ArrayList<T> list) {
        try (PrintWriter pw = new PrintWriter(new File(filename))) {
            for (T item : list) {
                if (item instanceof Student) pw.println(((Student) item).toCSV());
                else if (item instanceof Club) pw.println(((Club) item).toCSV());
                else if (item instanceof Activity) pw.println(((Activity) item).toCSV());
            }
        } catch (Exception e) {
            System.out.println("Error saving " + filename + ": " + e.getMessage());
        }
    }

    private ArrayList<Student> loadStudents(String filename) {
        ArrayList<Student> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) list.add(Student.fromCSV(line));
        } catch (Exception e) { /* ignore if file not found */ }
        return list;
    }

    private ArrayList<Club> loadClubs(String filename) {
        ArrayList<Club> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) list.add(Club.fromCSV(line));
        } catch (Exception e) { }
        return list;
    }

    private ArrayList<Activity> loadActivities(String filename) {
        ArrayList<Activity> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) list.add(Activity.fromCSV(line));
        } catch (Exception e) { }
        return list;
    }

    // ===================== Helper Methods =====================
    private Student findStudentById(String studentId) {
        for (Student s : students) if (s.getStudentId().equals(studentId)) return s;
        return null;
    }

    private Club findClubById(String clubId) {
        for (Club c : clubs) if (c.getClubId().equals(clubId)) return c;
        return null;
    }

    private Activity findActivityById(String activityId) {
        for (Activity a : activities) if (a.getActivityId().equals(activityId)) return a;
        return null;
    }
  
}