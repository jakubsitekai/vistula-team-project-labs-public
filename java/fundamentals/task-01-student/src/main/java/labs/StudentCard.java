package labs;

public class StudentCard implements StudentInfo {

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
        return new StudentCard( "vistula-team-project-72662-new", 1);
    }
}