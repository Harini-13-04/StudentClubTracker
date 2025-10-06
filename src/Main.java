public class Main {
    public static void main(String[] args) {
        Tracker tracker = new Tracker();

        // Load previous data
        tracker.loadData();

        // Add new data
        tracker.addStudent("S1", "Alice", "CSE");
        tracker.addStudent("S2", "Bob", "ECE");
        tracker.addClub("C1", "Coding Club");
        tracker.assignStudentToClub("S1", "C1");
        tracker.assignStudentToClub("S2", "C1");
        tracker.addActivity("A1", "C1", "Hackathon", "2025-10-06", 10);
        tracker.recordParticipation("A1", "S1");
        tracker.recordParticipation("A1", "S2");

        // Show everything
        tracker.showStudents();
        tracker.showClubs();
        tracker.showActivities();
        tracker.showLeaderboard();

        // Save data
        tracker.saveData();
    }
}