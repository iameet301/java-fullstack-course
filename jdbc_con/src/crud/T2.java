package crud;

import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;
import java.sql.SQLException;


public class T2 {
	JdbcRowSet jdbcRowSet=RowSetProvider.newFactory().createJdbcRowSet();
	jdbcRowSet.SetUrl("jdbc:musql://localhost:3306/crud");
	jdbcRowSet.SetUsername("root");
	jdbcRowSet.SetPassword("");
	jdbcRowSet.SetCommand("select * from employees");
	
	jdbcRowSet.execute();
	
	while(jdbcSet.next()) {
		System.out.println(jdbcRowSet.getInt("id")+" "+jdbcRowSet.getString("name")+" "+jdbcRowSet.getDouble("salary"));
	}
	jdbcRowSet.close();
}

