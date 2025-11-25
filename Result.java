public class Result {
    private int resultId;
    private int studentId;
    private int marks;
    private String grade;

    public Result(int sid, int marks, String grade) {
        this.studentId = sid;
        this.marks = marks;
        this.grade = grade;
    }

    public Result(int rid, int sid, int marks, String grade) {
        this.resultId = rid;
        this.studentId = sid;
        this.marks = marks;
        this.grade = grade;
    }

    public int getResultId() { return resultId; }
    public int getStudentId() { return studentId; }
    public int getMarks() { return marks; }
    public String getGrade() { return grade; }

    public void setResultId(int id) { this.resultId = id; }
}
