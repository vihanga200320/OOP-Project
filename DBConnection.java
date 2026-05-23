package Database;

import java.sql.*;

public class DBConnection {
    //Abstraction + Encapsulation
    private static final String URL="jdbc:mysql://localhost:3306/techpoint36";
    private static final String USER="root";
    private static final String PASSWORD="";
  
    //static method
    public static Connection getConnection()throws SQLException{
                return DriverManager.getConnection(URL,USER,PASSWORD);
}
}

