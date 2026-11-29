import java.sql.*;
import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students =
            new ArrayList<>();

    // Retrieve records from MySQL
    public void loadStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con =
                     DBConnection.getConnection();
             Statement st =
                     con.createStatement();
             ResultSet rs =
                     st.executeQuery(sql)) {

            while (rs.next()) {

                Student s = new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("department"),
                        rs.getInt("age"),
                        rs.getDouble("marks"));

                students.add(s);
            }

            System.out.println("Students Loaded");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display Students
    public void displayStudents() {

        System.out.println("\nStudent Details");

        for (Student s : students) {

            System.out.println(
                    s.getStudentId() + " "
                    + s.getStudentName() + " "
                    + s.getDepartment() + " "
                    + s.getAge() + " "
                    + s.getMarks());
        }
    }

    // Search by ID
    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                System.out.println(
                        "\nFound : "
                        + s.getStudentName());

                return;
            }
        }

        System.out.println("Student Not Found");
    }

    // Display Department Students
    public void departmentStudents(
            String department) {

        System.out.println(
                "\nDepartment : " + department);

        for (Student s : students) {

            if (s.getDepartment()
                    .equalsIgnoreCase(department)) {

                System.out.println(
                        s.getStudentName());
            }
        }
    }

    // Update Marks
    public void updateMarks(
            int id,
            double newMarks) {

        String sql =
        "UPDATE students SET marks=? WHERE student_id=?";

        try (Connection con =
                     DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setDouble(1, newMarks);
            ps.setInt(2, id);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                for (Student s : students) {

                    if (s.getStudentId() == id) {

                        s.setMarks(newMarks);
                        break;
                    }
                }

                System.out.println(
                        "Marks Updated");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        String sql =
        "DELETE FROM students WHERE student_id=?";

        try (Connection con =
                     DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                students.removeIf(
                        s -> s.getStudentId()
                                == id);

                System.out.println(
                        "Student Deleted");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Total Students
    public void totalStudents() {

        System.out.println(
                "\nTotal Students : "
                        + students.size());
    }
}