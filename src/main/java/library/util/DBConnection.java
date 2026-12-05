package library.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static Properties config;

    private DBConnection() {
    }

    private static Properties load() throws SQLException {
        if (config == null) {
            Path file = Paths.get("config.properties");
            if (!Files.exists(file)) {
                throw new SQLException("config.properties file not found. Copy config.properties.example to config.properties and write your MySQL password.");
            }
            Properties props = new Properties();
            try (InputStream in = Files.newInputStream(file);
                 InputStreamReader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                props.load(reader);
            } catch (IOException e) {
                throw new SQLException("Could not read config.properties", e);
            }
            config = props;
        }
        return config;
    }

    public static Connection getConnection() throws SQLException {
        Properties props = load();
        return DriverManager.getConnection(props.getProperty("db.url"), props.getProperty("db.user"), props.getProperty("db.password"));
    }
}
