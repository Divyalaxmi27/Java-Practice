import java.sql.*;

public class Main {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root",
                "YOUR_PASSWORD"
            );

            String sql = "INSERT INTO students VALUES (1, 'Divya', 'IT', 18)";

            Statement st = con.createStatement();

            st.executeUpdate(sql);

            System.out.println("Student Added Successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
