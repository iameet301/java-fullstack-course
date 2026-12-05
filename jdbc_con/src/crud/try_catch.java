package crud;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class try_catch {
	public static void main(String[] args) throws ClassNotFoundException, SQLException{

		try(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/crud","root","");
				Statement statement = connection.createStatement();
				
				ResultSet rs=statement.executeQuery("select * from employees");
				
				){
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2));
				//hi
			}
		}
	
	}				
		
	}


