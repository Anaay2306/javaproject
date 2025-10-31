package database;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class DBUtil {
    private static final String DATABASE_PATH = "resources" + File.separator + "foodstorage.db";
    private static final String JDBC_URL = "jdbc:sqlite:" + DATABASE_PATH;

    private DBUtil() {}

    public static void initializeDatabase() {
        ensureResourcesDirectoryExists();
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("SQLite JDBC driver not found", e);
        }
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS food_items (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                            "name TEXT, " +
                            "category TEXT, " +
                            "quantity INTEGER, " +
                            "expiry_date TEXT" +
                            ")"
            );
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize database", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL);
    }

    public static ResultSet selectAllFoodItems(Connection connection) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT id, name, category, quantity, expiry_date FROM food_items");
        return statement.executeQuery();
    }

    public static void insertFoodItem(Connection connection, String name, String category, int quantity, String expiryDate) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO food_items(name, category, quantity, expiry_date) VALUES (?, ?, ?, ?)")) {
            statement.setString(1, name);
            statement.setString(2, category);
            statement.setInt(3, quantity);
            statement.setString(4, expiryDate);
            statement.executeUpdate();
        }
    }

    public static void deleteFoodItemById(Connection connection, int id) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM food_items WHERE id = ?")) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    private static void ensureResourcesDirectoryExists() {
        File resourcesDir = new File("resources");
        if (!resourcesDir.exists()) {
            resourcesDir.mkdirs();
        }
    }
}


