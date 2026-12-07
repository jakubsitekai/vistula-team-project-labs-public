package labs;
public class StudentCard implements StudentInfo {
    private String studentId;
    private int group;
    private String studentName = "Vladyslav-Khoroshun";

    public StudentCard(String studentId, int group) {
        this.studentId = studentId;
        this.group = group;
    }

    public String getStudentId() { return this.studentId; }
    public int getGroup() { return this.group; }
    public String getName() { return this.studentName; }
    public String getStudentName() { return this.studentName; }

    public static StudentCard me() {
        return new StudentCard("71536", 5);
    }
}
