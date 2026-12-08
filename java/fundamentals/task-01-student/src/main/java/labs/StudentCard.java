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
        return "Student ID: " + this.studentId;
    }

    @Override
    public int getGroup() {
        return this.group;
    }

    public static StudentCard me() {

        return new StudentCard("dev-72011", 4);

    }
}
