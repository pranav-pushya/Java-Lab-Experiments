import java.sql.*;
import java.util.Scanner;
public class Lab13_StudentCRUD {
    public static void main(String[] args) throws SQLException {
        try(Connection con=Lab10_DatabaseConnection.connect(); Scanner sc=new Scanner(System.in)) {
            while(true) {
                System.out.println("1 Add 2 Display 3 Search 4 Update 5 Delete 6 Exit");
                int choice=sc.nextInt();
                if(choice==6) break;
                try {
                    if(choice==1) {
                        System.out.println("ID Name Course Marks:");
                        try(PreparedStatement p=con.prepareStatement("INSERT INTO Student VALUES(?,?,?,?)")) {
                            p.setInt(1,sc.nextInt()); p.setString(2,sc.next()); p.setString(3,sc.next()); p.setDouble(4,sc.nextDouble());
                            System.out.println("Added "+p.executeUpdate());
                        }
                    } else if(choice==2 || choice==3) {
                        String sql="SELECT * FROM Student";
                        if(choice==3) sql+=" WHERE id=?";
                        try(PreparedStatement p=con.prepareStatement(sql)) {
                            if(choice==3) { System.out.println("ID:"); p.setInt(1,sc.nextInt()); }
                            try(ResultSet rs=p.executeQuery()) {
                                while(rs.next()) System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
                            }
                        }
                    } else if(choice==4) {
                        System.out.println("New marks and ID:");
                        try(PreparedStatement p=con.prepareStatement("UPDATE Student SET marks=? WHERE id=?")) {
                            p.setDouble(1,sc.nextDouble()); p.setInt(2,sc.nextInt());
                            System.out.println("Updated "+p.executeUpdate());
                        }
                    } else if(choice==5) {
                        System.out.println("ID:");
                        try(PreparedStatement p=con.prepareStatement("DELETE FROM Student WHERE id=?")) {
                            p.setInt(1,sc.nextInt()); System.out.println("Deleted "+p.executeUpdate());
                        }
                    } else System.out.println("Invalid choice");
                } catch(SQLException e) { System.out.println(e.getMessage()); }
            }
        }
    }
}
