public class Student {
    private int studentId;
    private String name;
    private String course;

    public Student() {}

    public Student(int id, String name, String course) {
        this.studentId = id;
        this.name = name;
        this.course = course;
    }

    public Student(String name, String course) {
        this.name = name;
        this.course = course;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getCourse() { return course; }

    public void setStudentId(int id) { this.studentId = id; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String c) { this.course = c; }

    public String toString() {
        return studentId + " - " + name + " (" + course + ")";
    }
}
