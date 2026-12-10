import java.sql.*;
import java.util.ArrayList;
public class Lab14_ResultSetMapping {
    static class Student {
        int id; String name,course; double marks;
        Student(int i,String n,String c,double m) { id=i; name=n; course=c; marks=m; }
        public String toString() { return id+" "+name+" "+course+" "+marks; }
    }
    public static void main(String[] args) throws SQLException {
        ArrayList<Student> list=new ArrayList<>();
        try(Connection con=Lab10_DatabaseConnection.connect(); Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("SELECT * FROM Student")) {
            while(rs.next()) list.add(new Student(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4)));
        }
        for(Student s:list) System.out.println(s);
    }
}
