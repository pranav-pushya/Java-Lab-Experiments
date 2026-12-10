import java.sql.*;
public class Lab12_PreparedStatement {
    public static void main(String[] args) throws SQLException {
        try(Connection con=Lab10_DatabaseConnection.connect()) {
            try(PreparedStatement p=con.prepareStatement("INSERT IGNORE INTO Student VALUES(?,?,?,?)")) {
                p.setInt(1,22); p.setString(2,"Simran"); p.setString(3,"CSE"); p.setDouble(4,89);
                System.out.println("Added "+p.executeUpdate());
            }
            int id=22;
            System.out.println("Concatenation: SELECT * FROM Student WHERE id="+id);
            try(PreparedStatement p=con.prepareStatement("SELECT * FROM Student WHERE id=?")) {
                p.setInt(1,id);
                try(ResultSet rs=p.executeQuery()) {
                    if(rs.next()) System.out.println("Found "+rs.getString("name"));
                }
            }
            try(PreparedStatement p=con.prepareStatement("UPDATE Student SET marks=? WHERE id=?")) {
                p.setDouble(1,93); p.setInt(2,id);
                System.out.println("Updated "+p.executeUpdate());
            }
        }
    }
}
