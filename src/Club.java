 import java.util.ArrayList;

public class Club {
    private String clubId;
    private String name;
    private ArrayList<String> memberIds;
    private ArrayList<String> activityIds;

    public Club(String clubId, String name) {
        this.clubId = clubId;
        this.name = name;
        memberIds = new ArrayList<>();
        activityIds = new ArrayList<>();
    }

    public void addMember(String studentId) {
        if (!memberIds.contains(studentId)) memberIds.add(studentId);
    }

    public void addActivity(String activityId) {
        if (!activityIds.contains(activityId)) activityIds.add(activityId);
    }

    public void displayInfo() {
        System.out.println("Club ID: " + clubId);
        System.out.println("Name: " + name);
        System.out.println("Members: " + memberIds);
        System.out.println("Activities: " + activityIds);
        System.out.println("---------------------------");
    }

    // ===== CSV Methods =====
    public String toCSV() {
        return clubId + "," + name + "," + String.join(";", memberIds) + "," + String.join(";", activityIds);
    }

    public static Club fromCSV(String csvLine) {
        String[] parts = csvLine.split(",", -1);
        Club c = new Club(parts[0], parts[1]);
        if (!parts[2].isEmpty()) {
            for (String m : parts[2].split(";")) c.addMember(m);
        }
        if (!parts[3].isEmpty()) {
            for (String a : parts[3].split(";")) c.addActivity(a);
        }
        return c;
    }

    public String getClubId() { return clubId; }
}