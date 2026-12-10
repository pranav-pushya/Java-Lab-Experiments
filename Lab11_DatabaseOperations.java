import java.sql.*;
import java.util.Scanner;
public class Lab11_DatabaseOperations {
    public static void main(String[] args) throws SQLException {
        try(Connection con=Lab10_DatabaseConnection.connect(); Scanner sc=new Scanner(System.in)) {
            System.out.println("Unused ID, name, course, marks:");
            int id=sc.nextInt();
            try(PreparedStatement p=con.prepareStatement("INSERT INTO Student VALUES(?,?,?,?)")) {
                p.setInt(1,id); p.setString(2,sc.next()); p.setString(3,sc.next()); p.setDouble(4,sc.nextDouble());
                System.out.println("Added "+p.executeUpdate());
            }
            try(Statement st=con.createStatement()) {
                System.out.println("Updated "+st.executeUpdate("UPDATE Student SET marks=85 WHERE id="+id));
                try(ResultSet rs=st.executeQuery("SELECT * FROM Student")) {
                    while(rs.next()) System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getDouble(4));
                }
                System.out.println("Deleted "+st.executeUpdate("DELETE FROM Student WHERE id="+id));
            }
        }
    }
}
