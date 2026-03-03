package employee_model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class employee_dao {
	private final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private final String URL = "jdbc:mysql://localhost:3306/employe";
	private final String USERNAME = "root";
	private final String PASSWORD = "ayush7697";

	public Connection getConnection() {
		Connection con = null;

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

		return con;
	}

	public int insert(employee st) {
		int i = 0;
		Connection con = getConnection();
		try {
			PreparedStatement pt = con
					.prepareStatement("insert into EmployeeData(name, age, salary, gender) values(?,?,?,?)");
			pt.setString(1, st.getName());
			pt.setInt(2, st.getAge());
			pt.setInt(3, st.getSalary());
			pt.setString(4, st.getGender());

			i = pt.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return i;
	}

}
