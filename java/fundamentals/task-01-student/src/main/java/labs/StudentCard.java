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
        return new StudentCard("73399", 11); // замени 11 на номер своей группы
    }
}