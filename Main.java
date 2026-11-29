public class Main {

    public static void main(String[] args) {

        StudentManager sm =
                new StudentManager();

        sm.loadStudents();

        sm.displayStudents();

        sm.searchStudent(101);

        sm.departmentStudents("CSE");

        sm.updateMarks(101, 95);

        sm.displayStudents();

        sm.deleteStudent(105);

        sm.totalStudents();
    }
}