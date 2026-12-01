package crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class try_resource {
	public static void main(String[] args) throws SQLException {
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/crud","root","");
		Statement statement = connection.createStatement(
				ResultSet.TYPE_SCROLL_SENSITIVE,
				ResultSet.CONCUR_UPDATABLE
				);
		ResultSet r= statement.executeQuery("select * from employees");
		
		while(r.next()) {
			System.out.println(r.getInt(1) +" "+ r.getString(2));
		}
		//insert operation
		//r.moveToInsertRow();
		//r.updateInt(1, 101);
		//r.updateString(2, "happy");
		//r.insertRow();
		
		//System.out.println("data added");
		
				r.beforeFirst();
				while(r.next()) {
					if(r.getInt(1)==1) {
						r.updateString(2, "Pratik");
						r.updateRow();
						System.out.println("Data Updated");
					}
				}
				
			}
		}
