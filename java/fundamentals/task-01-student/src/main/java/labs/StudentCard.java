package labs;

public class StudentCard implements StudentInfo {
    public StudentCard(String studentId, int group) { /* TODO */ }
    public String getStudentId() { return ""; }
    public int getGroup() { return 0; }
    public static StudentCard me() { return new StudentCard("TODO", 0); }
}
    private final String studentId;
    private final int group;

    public StudentCard(String studentId, int group) {
        this.studentId = studentId;
        this.group = group;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getGroup() {
        return group;
    }

    public static StudentCard me() {
        return new StudentCard("73740_Kamal_Abbasli", 1);
    }
}
