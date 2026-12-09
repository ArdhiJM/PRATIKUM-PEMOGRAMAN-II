package inventaris.db;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DbConfig {

    public static final String ENV_URL = "PP2_DB_URL";
    public static final String ENV_USER = "PP2_DB_USER";
    public static final String ENV_PASSWORD = "PP2_DB_PASSWORD";
    private static final Path EXTERNAL_CONFIG_PATH = Paths.get("config", "db.properties");

    private DbConfig() {
    }

    public static Connection bukaKoneksi() throws SQLException {
        String url = System.getenv(ENV_URL);
        String user = System.getenv(ENV_USER);
        String password = System.getenv(ENV_PASSWORD);

        if (url == null && user == null && password == null && Files.isRegularFile(EXTERNAL_CONFIG_PATH)) {
            Properties props = muatDariFileEksternal();
            url = props.getProperty(ENV_URL);
            user = props.getProperty(ENV_USER);
            password = props.getProperty(ENV_PASSWORD);
        }

        if (url == null || url.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Konfigurasi koneksi belum tersedia: " + ENV_URL + " belum diatur.");
        }
        if (user == null || user.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Konfigurasi koneksi belum tersedia: " + ENV_USER + " belum diatur.");
        }
        if (password == null) {
            throw new IllegalStateException(
                    "Konfigurasi koneksi belum tersedia: " + ENV_PASSWORD + " belum diatur.");
        }

        return DriverManager.getConnection(url.trim(), user.trim(), password);
    }

    private static Properties muatDariFileEksternal() {
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(EXTERNAL_CONFIG_PATH)) {
            props.load(in);
            return props;
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Gagal membaca berkas konfigurasi eksternal: " + EXTERNAL_CONFIG_PATH, e);
        }
    }
}
