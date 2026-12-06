package crud;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {
	public static void main(String[] args) {
		
			Connection connection;
			try {
				connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/crud","root","");
				Statement statement=connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
				ResultSet resultSet =statement.executeQuery("select * from employees");
				while(resultSet.next()) {
					System.out.println(resultSet.getInt(1)+" "+resultSet.getString(2));
				}
				while(resultSet.previous()) {
					System.out.println(resultSet.getInt(1)+" "+resultSet.getString(2));
				}
				resultSet.first();
				System.out.println(resultSet.getInt(1)+" "+resultSet.getString(2));
				resultSet.last();
				System.out.println(resultSet.getInt(1)+" "+resultSet.getString(2));
				resultSet.absolute(3);
				System.out.println(resultSet.getInt(1)+" "+resultSet.getString(2));
				resultSet.absolute(3);
				resultSet.absolute(1);
				
			} catch (SQLException e) {
				// TODO Auto-generated catch blockl
				e.printStackTrace();
			}
			
			
		
	}
}
