import java.sql.*;

public class IrisJDBCExample {

    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to PostgreSQL!");

            connection.setAutoCommit(true);

            // CREATE
            String insertSQL = "INSERT INTO iris (id, sepallength, sepalwidth, petallength, petalwidth, species) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(insertSQL)) {
                stmt.setInt(1, 151);
                stmt.setDouble(2, 5.1);
                stmt.setDouble(3, 3.5);
                stmt.setDouble(4, 1.4);
                stmt.setDouble(5, 0.2);
                stmt.setString(6, "Iris-setosa");
                int rowsInserted = stmt.executeUpdate();
                System.out.println("Rows inserted: " + rowsInserted);
            }

            // READ
            String selectSQL = "SELECT * FROM iris WHERE sepallength > ?";
            try (PreparedStatement stmt = connection.prepareStatement(selectSQL)) {
                stmt.setDouble(1, 5.0);
                ResultSet rs = stmt.executeQuery();

                System.out.println("\n Iris flowers with SepalLength > 5.0:");
                while (rs.next()) {
                    System.out.printf("ID: %d | Species: %s | SepalLength: %.2f%n",
                            rs.getInt("id"),
                            rs.getString("species"),
                            rs.getDouble("sepallength"));
                }
            }

            // UPDATE
            String updateSQL = "UPDATE iris SET petalwidth = ? WHERE id = ?";
            try (PreparedStatement stmt = connection.prepareStatement(updateSQL)) {
                stmt.setDouble(1, 1.8);
                stmt.setInt(2, 10);
                int rowsUpdated = stmt.executeUpdate();
                System.out.println("\nRows updated: " + rowsUpdated);
            }

            // DELETE
            String deleteSQL = "DELETE FROM iris WHERE id = ?";
            try (PreparedStatement stmt = connection.prepareStatement(deleteSQL)) {
                stmt.setInt(1, 151);
                int rowsDeleted = stmt.executeUpdate();
                System.out.println("Rows deleted: " + rowsDeleted);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
