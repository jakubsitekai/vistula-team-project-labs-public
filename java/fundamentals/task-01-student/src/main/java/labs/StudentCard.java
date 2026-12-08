package labs;
public class StudentCard implements StudentInfo {
    public StudentCard(String studentId, int group) {
        this.StudentId = studentId;
        this.group = group;
    }

    @Override
    public String getStudentId() { return studentId; }
    @Override
    public int getGroup() { return group; }
    @Override
    public static StudentCard me() { return new StudentCard("vistula-team-project-73799", 4); }
    }
}
