package br.com.zoologico;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** DAO: reúne as operações de persistência dos animais. */
public class AnimalDAO {
    public void cadastrar(Animal a) throws SQLException {
        String sql="INSERT INTO animais(nome,especie,sexo,peso,idade,habitat,disponibilidade) VALUES(?,?,?,?,?,?,?)";
        try(Connection c=Database.conectar(); PreparedStatement p=c.prepareStatement(sql)) {
            preencher(p,a); p.executeUpdate();
        }
    }
    public List<Animal> listarTodos() throws SQLException {
        List<Animal> lista=new ArrayList<>();
        try(Connection c=Database.conectar();
            PreparedStatement p=c.prepareStatement("SELECT * FROM animais ORDER BY id");
            ResultSet r=p.executeQuery()) {
            while(r.next()) lista.add(new Animal(r.getInt("id"),r.getString("nome"),
                r.getString("especie"),r.getString("sexo"),r.getDouble("peso"),
                r.getInt("idade"),r.getString("habitat"),r.getString("disponibilidade")));
        }
        return lista;
    }
    public void atualizar(Animal a) throws SQLException {
        String sql="UPDATE animais SET nome=?,especie=?,sexo=?,peso=?,idade=?,habitat=?,disponibilidade=? WHERE id=?";
        try(Connection c=Database.conectar(); PreparedStatement p=c.prepareStatement(sql)) {
            preencher(p,a); p.setInt(8,a.getId()); p.executeUpdate();
        }
    }
    public void excluir(int id) throws SQLException {
        try(Connection c=Database.conectar(); PreparedStatement p=c.prepareStatement("DELETE FROM animais WHERE id=?")) {
            p.setInt(1,id); p.executeUpdate();
        }
    }
    private void preencher(PreparedStatement p, Animal a) throws SQLException {
        p.setString(1,a.getNome()); p.setString(2,a.getEspecie());
        p.setString(3,a.getSexo()); p.setDouble(4,a.getPeso());
        p.setInt(5,a.getIdade()); p.setString(6,a.getHabitat());
        p.setString(7,a.getDisponibilidade());
    }
}