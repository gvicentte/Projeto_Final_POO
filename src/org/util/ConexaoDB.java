package org.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {

    private static final String URL = "jdbc:postgresql://localhost:5432/sistema_vendas?currentSchema=sistema_vendas";
    private static final String USER = "postgres";
    private static final String PASS = "1508";

    public static Connection getConexao() {
        try {
            Class.forName("org.postgresql.Driver"); // segurança extra
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            throw new RuntimeException("Erro na conexão: " + e.getMessage());
        }
    }
}