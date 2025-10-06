import java.util.ArrayList;

public class Activity {
    private String activityId;
    private String clubId;
    private String name;
    private String date;
    private int points;
    private ArrayList<String> participantIds;

    public Activity(String activityId, String clubId, String name, String date, int points) {
        this.activityId = activityId;
        this.clubId = clubId;
        this.name = name;
        this.date = date;
        this.points = points;
        participantIds = new ArrayList<>();
    }

    public void addParticipant(String studentId) {
        if (!participantIds.contains(studentId)) participantIds.add(studentId);
    }

    public void displayInfo() {
        System.out.println("Activity ID: " + activityId);
        System.out.println("Club ID: " + clubId);
        System.out.println("Name: " + name);
        System.out.println("Date: " + date);
        System.out.println("Points: " + points);
        System.out.println("Participants: " + participantIds);
        System.out.println("---------------------------");
    }

    // ===== CSV Methods =====
    public String toCSV() {
        return activityId + "," + clubId + "," + name + "," + date + "," + points + "," + String.join(";", participantIds);
    }

    public static Activity fromCSV(String csvLine) {
        String[] parts = csvLine.split(",", -1);
        Activity a = new Activity(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4]));
        if (!parts[5].isEmpty()) {
            for (String p : parts[5].split(";")) a.addParticipant(p);
        }
        return a;
    }

    public String getActivityId() { return activityId; }
    public int getPoints() { return points; }
}