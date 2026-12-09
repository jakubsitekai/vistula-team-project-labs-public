package labs;
public class StudentCard implements StudentInfo {
    private final int group;
    private final String studentId;
    public StudentCard(String studentId, int group) 
    {
        this.studentId = studentId;
        this.group = group;
    }
    public String getStudentId() 
    {
        return studentId;
    }
    public int getGroup() 
    { 
        return group; 
    }
    public static StudentCard me() 
    { 
        return new StudentCard("vistula-team-project-73196", 6); 
    }
}
