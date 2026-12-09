package labs;

public class StudentCard implements StudentInfo {
    private final String studentId;
    private final int group;

    public StudentCard(String studentId, int group) {
        this.studentId = studentId;
        this.group = group;
    }

    @Override
    public String getStudentId() {
        return studentId;
    }

    @Override
    public int getGroup() {
        return group;
    }

    public static StudentCard me() {
        return new StudentCard("subhan73592", 11); // <-- change 11 to your group number
    }
}