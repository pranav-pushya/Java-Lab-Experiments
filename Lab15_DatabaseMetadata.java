import java.sql.*;
public class Lab15_DatabaseMetadata {
    public static void main(String[] args) throws SQLException {
        try(Connection con=Lab10_DatabaseConnection.connect(); Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("SELECT * FROM Student")) {
            DatabaseMetaData db=con.getMetaData();
            System.out.println(db.getDatabaseProductName()+" "+db.getDatabaseProductVersion());
            System.out.println(db.getDriverName()+" "+db.getDriverVersion());
            ResultSetMetaData cols=rs.getMetaData();
            System.out.println("Columns: "+cols.getColumnCount());
            for(int i=1;i<=cols.getColumnCount();i++)
                System.out.println(cols.getTableName(i)+" "+cols.getColumnName(i)+" "+cols.getColumnTypeName(i));
        }
    }
}
