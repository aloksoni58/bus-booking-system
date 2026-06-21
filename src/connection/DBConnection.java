package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	public static final String url = "jdbc:mysql://localhost:3306/bus_db";

	public static final String username = "root";

	public static final String password = "password";

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, username, password);
	}
}
