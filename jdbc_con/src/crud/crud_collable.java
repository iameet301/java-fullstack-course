package crud;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class crud_collable {

	    private static final String URL = "jdbc:mysql://localhost:3306/crud";
	    private static final String USER = "root";
	    private static final String PASSWORD = "";	
	   
	    public static Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    }

	    public static void main(String[] args) {
	        try (Connection connection = getConnection();
	             Scanner sc = new Scanner(System.in)) {

	            System.out.println("Connected to MySQL database 'crud' successfully.");
	            int choice = 0;

	            do {
	                System.out.println("\n-------- CallableStatement CRUD --------");
	                System.out.println("1. Insert Employee");
	                System.out.println("2. Update Employee");
	                System.out.println("3. Delete Employee");
	                System.out.println("4. Get All Employees");
	                System.out.println("5. Get Total Employee Count (OUT param)");
	                System.out.println("6. Exit");
	                System.out.print("Enter your choice: ");

	                choice = sc.nextInt();
	                sc.nextLine(); // Consume leftover newline

	                try {
	                    switch (choice) {
	                        case 1:
	                            insertEmployee(connection, sc);
	                            break;
	                        case 2:
	                            updateEmployee(connection, sc);
	                            break;
	                        case 3:
	                            deleteEmployee(connection, sc);
	                            break;
	                        case 4:
	                            getAllEmployees(connection);
	                            break;
	                        case 5:
	                            getEmployeeCount(connection);
	                            break;
	                        case 6:
	                            System.out.println("Exiting application...");
	                            break;
	                        default:
	                            System.err.println("Invalid choice. Enter 1 to 6.");
	                    }
	                } catch (SQLException e) {
	                    System.err.println("Operation failed: " + e.getMessage());
	                }

	            } while (choice != 6);

	        } catch (SQLException e) {
	            System.err.println("Database connection failed: " + e.getMessage());
	        }
	    }

	    // CREATE
	    private static void insertEmployee(Connection conn, Scanner sc) throws SQLException {
	        System.out.print("Enter ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter City: ");
	        String city = sc.nextLine();

	        System.out.print("Enter Department: ");
	        String dept = sc.nextLine();

	        String sql = "{call insert_employee(?, ?, ?, ?)}";
	        try (CallableStatement cs = conn.prepareCall(sql)) {
	            cs.setInt(1, id);
	            cs.setString(2, name);
	            cs.setString(3, city);
	            cs.setString(4, dept);

	            int rows = cs.executeUpdate();
	            System.out.println(rows + " employee inserted successfully.");
	        }
	    }

	    // UPDATE
	    private static void updateEmployee(Connection conn, Scanner sc) throws SQLException {
	        System.out.print("Enter Employee ID to update: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter New Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter New City: ");
	        String city = sc.nextLine();

	        System.out.print("Enter New Department: ");
	        String dept = sc.nextLine();

	        String sql = "{call update_employee(?, ?, ?, ?)}";
	        try (CallableStatement cs = conn.prepareCall(sql)) {
	            cs.setInt(1, id);
	            cs.setString(2, name);
	            cs.setString(3, city);
	            cs.setString(4, dept);

	            int rows = cs.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Employee updated successfully.");
	            } else {
	                System.out.println("No employee found with ID " + id);
	            }
	        }
	    }

	    // DELETE
	    private static void deleteEmployee(Connection conn, Scanner sc) throws SQLException {
	        System.out.print("Enter Employee ID to delete: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        String sql = "{call delete_employee(?)}";
	        try (CallableStatement cs = conn.prepareCall(sql)) {
	            cs.setInt(1, id);

	            int rows = cs.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Employee deleted successfully.");
	            } else {
	                System.out.println("No employee found with ID " + id);
	            }
	        }
	    }

	    // READ ALL
	    private static void getAllEmployees(Connection conn) throws SQLException {
	        String sql = "{call get_all_employees()}";
	        try (CallableStatement cs = conn.prepareCall(sql);
	             ResultSet rs = cs.executeQuery()) {

	            System.out.println("==============================================================");
	            System.out.printf("%-6s %-18s %-15s %-15s%n", "ID", "Name", "City", "Department");
	            System.out.println("--------------------------------------------------------------");

	            boolean hasRows = false;
	            while (rs.next()) {
	                hasRows = true;
	                System.out.printf("%-6d %-18s %-15s %-15s%n",
	                        rs.getInt("id"),
	                        rs.getString("name"),
	                        rs.getString("city"),
	                        rs.getString("department"));
	            }
	            if (!hasRows) {
	                System.out.println("No records found.");
	            }
	            System.out.println("==============================================================");
	        }
	    }

	    // READ USING OUT PARAMETER
	    private static void getEmployeeCount(Connection conn) throws SQLException {
	        String sql = "{call get_employee_count(?)}";
	        try (CallableStatement cs = conn.prepareCall(sql)) {
	            cs.registerOutParameter(1, Types.INTEGER);
	            cs.execute();

	            int total = cs.getInt(1);
	            System.out.println("Total employees in table: " + total);
	        }
	    }
}
