package crud;
import java.sql.*;
import java.util.Scanner;
public class crud1 {

	
	    public static void main(String[] args) throws SQLException {

	        String url = "jdbc:mysql://localhost:3306/";

	        Connection connection = DriverManager.getConnection(url, "root", "");
	        Statement statement = connection.createStatement();

	        Scanner sc = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("--------> Complete Crud Project <--------");
	            System.out.println("# 1 Create Schema ");
	            System.out.println("# 2 Create Table ");
	            System.out.println("# 3 Insert Data ");
	            System.out.println("# 4 Update Data ");
	            System.out.println("# 5 Delete Data ");
	            System.out.println("# 6 Get all Data ");
	            System.out.println("# 7 Exit");

	            System.out.println();
	            System.out.println("Enter your Choice : ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1: {

	                    String createSchema = "CREATE SCHEMA IF NOT EXISTS crud";
	                    statement.execute(createSchema);
	                    System.out.println("Schema Created Succesfully..");
	                    break;

	                }

	                case 2: {
	                    statement.execute("USE crud");
	                    String createTable = "CREATE TABLE IF NOT EXISTS employee("
	                            + "id INT PRIMARY KEY,"
	                            + "name VARCHAR(45),"
	                            + "city VARCHAR(45),"
	                            + "department VARCHAR(45)"
	                            + ")";
	                    statement.execute(createTable);
	                    System.out.println("Table create succesfully..");
	                    break;

	                }
	                case 3: {
	                    statement.execute("USE crud");

	                    System.out.println("Enter id : ");
	                    int id = sc.nextInt();

	                    System.out.println("Enter name : ");
	                    String name = sc.next();

	                    System.out.println("Enter City : ");
	                    String city = sc.next();

	                    System.out.println("Enter Department : ");
	                    String dept = sc.next();

	                    String insertQuery = "INSERT INTO employee "
	                            + "VALUES "
	                            + "(" + id + ",'" + name + "','" + city + "','" + dept + "')";

	                    statement.execute(insertQuery);
	                    System.out.println("Data inserted with id " + id + " succesfully ..");
	                    break;
	                }
	                case 4: {
	                    statement.execute("USE crud");
	                    System.out.println("Enter the id you want to update .. ");
	                    int id = sc.nextInt();

	                    System.out.println("Enter new name : ");
	                    String name = sc.next();

	                    System.out.println("Enter new city : ");
	                    String city = sc.next();

	                    System.out.println("Enter new Department : ");
	                    String dept = sc.next();

	                    String updateQuery = "UPDATE employee "
	                            + "SET name = '" + name + "', city = '" + city + "', department = '" + dept + "'"
	                            + "WHERE id = " + id + "";

	                    statement.execute(updateQuery);
	                    System.out.println("Data Updated Succesfully..");
	                    break;
	                }
	                case 5: {
	                    statement.execute("USE crud");

	                    System.out.println("Enter id whos data you want to delete");
	                    int id = sc.nextInt();

	                    String deleteQuery = "DELETE FROM employee WHERE id = " + id + "";
	                    statement.execute(deleteQuery);
	                    System.out.println("Data deleted succesfully..");
	                    break;
	                }
	                case 6: {
	                    statement.execute("USE crud");

	                    String getAll = " SELECT * FROM employee ";
	                    ResultSet result = statement.executeQuery(getAll);

	                    System.out.println("==============================================================");
	                    while (result.next()) {
	                        System.out.println(result.getInt("id") + " " + result.getString("name") + " "
	                        + result.getString("city") + " " + result.getString("department"));
	                    }
	                    System.out.println("==============================================================");

	                    break;

	                }
	                case 7: {
	                    System.out.println("Exit From Application..");
	                    break;
	                }
	                default:
	                    System.err.println("Invalid Input ");
	                    break;
	            }

	        } while (choice != 7);

	    }
}
