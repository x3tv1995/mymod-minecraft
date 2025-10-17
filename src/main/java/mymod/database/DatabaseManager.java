package mymod.database;

import java.sql.*;
import java.util.UUID;
import java.util.logging.Logger;

public class DatabaseManager {
    private static Connection connection;
    private static   Logger logger = Logger.getLogger("DatabaseManager");

    public static void init() {
        logger.info("Инитилизация БД");
        try {
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/minecraft",
                    "postgres",
                    "postgres"
            );
            createTable();
            logger.info("Бд подключена");
        } catch (Exception e) {
            logger.warning(e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createTable() throws SQLException {
        logger.info("Создание БД");
        String sql = """
            CREATE TABLE IF NOT EXISTS messages (
                id SERIAL PRIMARY KEY,
                 uuid TEXT NOT NULL,
                text VARCHAR(256) NOT NULL
            );
            """;
        logger.info("пробую подключиться ");
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        }
    }

    public static void saveMessage(UUID uuid, String text) {
        if (uuid == null || text == null || text.isEmpty()) {
            System.out.println("[DB] ***Невалидные данные: uuid=" + uuid + ", text='" + text + "'");
            return;
        }

        try (PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO messages (uuid, text) VALUES (?, ?)")) {
            stmt.setObject(1, uuid.toString());
            stmt.setString(2, text);
            stmt.executeUpdate();
            System.out.println("[DB] *** Добавлены данные");
        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}
