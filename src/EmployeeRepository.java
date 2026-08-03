import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeRepository {

    public static List<Employee> findAll() throws SQLException {

        List<Employee> employees = new ArrayList<>();

        Connection con = DBUtil.getConnection();
        String sql = "select * from employee";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while(rs.next()) {

            Employee employee =
                new Employee(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("phone"),
                    rs.getString("email")
                );

            employees.add(employee);
        }

        return employees;

    }
}

