import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO sdao = new StudentDAO();
        ResultDAO rdao = new ResultDAO();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Add Result");
            System.out.println("4. Show Results");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Name: ");
                String name = sc.next();
                System.out.print("Course: ");
                String course = sc.next();
                sdao.addStudent(new Student(name, course));
            }

            else if (ch == 2) {
                sdao.showStudents();
            }

            else if (ch == 3) {
                System.out.print("Student ID: ");
                int sid = sc.nextInt();
                System.out.print("Marks: ");
                int m = sc.nextInt();
                String g = GradeUtil.calc(m);
                rdao.addResult(new Result(sid, m, g));
            }

            else if (ch == 4) {
                rdao.showResults();
            }

            else {
                System.out.println("Thanks!");
                break;
            }
        }
    }
}
