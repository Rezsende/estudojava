package service;

import java.util.List;
import dao.PessoaDAO;
import model.Pessoa;

public class PessoaService {
    private PessoaDAO pessoaDAO;

    public PessoaService() {
        pessoaDAO = new PessoaDAO();
        pessoaDAO.criarTabela();
    }

    public void adicionarPessoa(String nome, int idade, String sobreNome) {
        Pessoa pessoa = new Pessoa(nome, idade, sobreNome);
        pessoaDAO.inserir(pessoa);
        System.out.println("Pessoa adicionada com sucesso!");
    }

    public void listarPessoas() {
        List<Pessoa> pessoas = pessoaDAO.listarTodos();

        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;
        }

        System.out.println("\n=== LISTA DE PESSOAS ===");
        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }
        System.out.println("Total: " + pessoas.size() + " pessoa(s)");
    }

    public void buscarPessoa(String nome) {
        List<Pessoa> pessoas = pessoaDAO.buscarPorNome(nome);

        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa encontrada com o nome: " + nome);
            return;
        }

        System.out.println("\n=== RESULTADO DA BUSCA ===");
        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }
        System.out.println("Encontrado(s): " + pessoas.size() + " pessoa(s)");
    }

    public void excluirPessoa(int id) {
        pessoaDAO.excluir(id);
    }
}
