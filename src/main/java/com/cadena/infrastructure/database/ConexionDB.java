package com.cadena.infrastructure.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Patrón Creacional: SINGLETON
 * Centraliza la conexión JDBC hacia la Base de Datos (Supabase PostgreSQL o MySQL local).
 * Lee dinámicamente las credenciales desde db.properties o variables de entorno.
 */
public class ConexionDB {
    private static volatile ConexionDB instancia;
    private Properties props;

    private ConexionDB() {
        cargarConfiguracion();
    }

    public static ConexionDB getInstancia() {
        if (instancia == null) {
            synchronized (ConexionDB.class) {
                if (instancia == null) {
                    instancia = new ConexionDB();
                }
            }
        }
        return instancia;
    }

    private void cargarConfiguracion() {
        props = new Properties();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                // Carga con UTF-8 para soportar caracteres como 'ñ' o tildes
                try (java.io.InputStreamReader reader = new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8)) {
                    props.load(reader);
                }
            } else {
                System.err.println("[ConexionDB] Aviso: db.properties no encontrado, usando defaults.");
            }
        } catch (IOException e) {
            System.err.println("[ConexionDB] Error cargando db.properties: " + e.getMessage());
        }
    }

    public Connection getConexion() throws SQLException {
        // 1. Prioridad: URL directa por variable de entorno o propiedad
        String customUrl = System.getenv("DB_URL");
        if (customUrl == null || customUrl.isBlank()) {
            customUrl = props.getProperty("db.url");
        }

        if (customUrl != null && !customUrl.isBlank()) {
            String user = props.getProperty("db.user", "postgres");
            String pass = props.getProperty("db.password", "");
            return DriverManager.getConnection(customUrl, user, pass);
        }

        // 2. Construcción estándar según db.type
        String type = props.getProperty("db.type", "postgresql");
        String host = props.getProperty("db.host", "localhost");
        String port = props.getProperty("db.port", "5432");
        String dbName = props.getProperty("db.name", "postgres");
        String user = props.getProperty("db.user", "postgres");
        String pass = props.getProperty("db.password", "");
        boolean ssl = Boolean.parseBoolean(props.getProperty("db.ssl", "true"));

        String jdbcUrl;
        if ("mysql".equalsIgnoreCase(type)) {
            jdbcUrl = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    host, port, dbName);
        } else {
            // PostgreSQL / Supabase
            jdbcUrl = String.format("jdbc:postgresql://%s:%s/%s%s",
                    host, port, dbName, ssl ? "?sslmode=require" : "");
        }

        return DriverManager.getConnection(jdbcUrl, user, pass);
    }

    public boolean probarConexion() {
        try (Connection conn = getConexion()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("[ConexionDB] Fallo en prueba de conexión: " + e.getMessage());
            return false;
        }
    }
}
