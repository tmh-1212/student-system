package config;

import java.io.*;
import java.util.*;
import java.util.logging.Logger;

public final class DBConfig {
    private static final Logger LOG = Logger.getLogger(DBConfig.class.getName());
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = DBConfig.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) { PROPS.load(in); LOG.info("Loaded db.properties from classpath."); }
            else LOG.warning("db.properties not found — using environment variables.");
        } catch (IOException e) {
            LOG.severe("Failed to read db.properties: " + e.getMessage());
        }
    }

    public static String getUrl()      { return get("db.url",      "DB_URL",      "jdbc:mysql://localhost:3306/student_db"); }
    public static String getUser()     { return get("db.user",     "DB_USER",     "root"); }
    public static String getPassword() { return get("db.password", "DB_PASSWORD", ""); }

    private static String get(String prop, String env, String def) {
        String v = PROPS.getProperty(prop);
        if (v != null && !v.isBlank()) return v;
        v = System.getenv(env);
        if (v != null && !v.isBlank()) return v;
        return def;
    }

    private DBConfig() {}
}
