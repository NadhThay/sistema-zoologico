package br.com.zoologico;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Gerencia a conexão e a criação da tabela SQLite. */
public final class Database {
    private static final String URL = "jdbc:sqlite:zoologico.db";
    private Database() {}
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }
    public static void criarTabela() {
        String sql = """
            CREATE TABLE IF NOT EXISTS animais (
              id INTEGER PRIMARY KEY AUTOINCREMENT,
              nome TEXT NOT NULL,
              especie TEXT NOT NULL,
              sexo TEXT NOT NULL,
              peso REAL NOT NULL,
              idade INTEGER NOT NULL,
              habitat TEXT NOT NULL,
              disponibilidade TEXT NOT NULL
            )
            """;
        try (Connection c=conectar(); Statement s=c.createStatement()) {
            s.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao preparar o banco de dados.",e);
        }
    }
}