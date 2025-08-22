package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Pessoa;
import utils.ConnectionFactory;

public class PessoaDAO {

    public void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS pessoas (" +
                "id SERIAL PRIMARY KEY, " +
                "nome VARCHAR(100) NOT NULL, " +
                "idade INTEGER NOT NULL)" +
                "sobre_nome VARCHAR(100), ";

        try (Connection conn = ConnectionFactory.getConnection();
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela 'pessoas' verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    public void inserir(Pessoa pessoa) {
        String sql = "INSERT INTO pessoas (nome, idade, sobre_nome) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, pessoa.getNome());
            pstmt.setInt(2, pessoa.getIdade());
            pstmt.setString(3, pessoa.getSobreNome());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao inserir pessoa: " + e.getMessage());
        }
    }

    public List<Pessoa> listarTodos() {
        List<Pessoa> pessoas = new ArrayList<>();
        String sql = "SELECT * FROM pessoas ORDER BY id";

        try (Connection conn = ConnectionFactory.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Pessoa pessoa = new Pessoa();
                pessoa.setId(rs.getInt("id"));
                pessoa.setNome(rs.getString("nome"));
                pessoa.setIdade(rs.getInt("idade"));
                pessoa.setSobreNome(rs.getString("sobre_nome"));
                pessoas.add(pessoa);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar pessoas: " + e.getMessage());
        }

        return pessoas;
    }

    public List<Pessoa> buscarPorNome(String nome) {
        List<Pessoa> pessoas = new ArrayList<>();
        String sql = "SELECT * FROM pessoas WHERE nome ILIKE ? ORDER BY id";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + nome + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Pessoa pessoa = new Pessoa();
                pessoa.setId(rs.getInt("id"));
                pessoa.setNome(rs.getString("nome"));
                pessoa.setIdade(rs.getInt("idade"));
                pessoa.setSobreNome(rs.getString("sobre_nome"));
                pessoas.add(pessoa);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar pessoas: " + e.getMessage());
        }

        return pessoas;
    }

    public void excluir(int id) {
        String sql = "DELETE FROM pessoas WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Pessoa com ID " + id + " excluída com sucesso!");
            } else {
                System.out.println("Nenhuma pessoa encontrada com ID " + id);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao excluir pessoa: " + e.getMessage());
        }
    }

}