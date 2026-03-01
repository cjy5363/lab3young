import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerMySQLCRUD {

    private static final String JDBC_URL = "jdbc:mysql://127.0.0.1:3306/customerdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "IST888IST888";

    public void runCRUD() {

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);

            // Insert
            insertCustomer(connection, "1", "Caiden Young", "123 Main St");
            insertCustomer(connection, "2", "Alice Smith", "456 Oak Ave");
            insertCustomer(connection, "3", "Bob Johnson", "789 Pine Rd");

            // Read
            readCustomers(connection);

            // Update
            updateCustomer(connection, "1", "Updated Address");

            // Read again
            readCustomers(connection);

            // Delete
            deleteCustomer(connection, "2");

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {

            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void insertCustomer(Connection connection,
                                String id,
                                String name,
                                String address) throws SQLException {

        String sql = "INSERT INTO customers (id, name, address) VALUES (?, ?, ?)";

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, id);
        preparedStatement.setString(2, name);
        preparedStatement.setString(3, address);
        preparedStatement.executeUpdate();
    }

    private void readCustomers(Connection connection) throws SQLException {

        String sql = "SELECT * FROM customers";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()) {
            System.out.println(
                    resultSet.getString("id") + " " +
                            resultSet.getString("name") + " " +
                            resultSet.getString("address"));
        }
    }

    private void updateCustomer(Connection connection,
                                String id,
                                String newAddress) throws SQLException {

        String sql = "UPDATE customers SET address = ? WHERE id = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, newAddress);
        preparedStatement.setString(2, id);
        preparedStatement.executeUpdate();
    }

    private void deleteCustomer(Connection connection,
                                String id) throws SQLException {

        String sql = "DELETE FROM customers WHERE id = ?";

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, id);
        preparedStatement.executeUpdate();
    }
}