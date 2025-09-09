package br.com.biblioteca.servidor;

import br.com.biblioteca.interfaces.Biblioteca;
import br.com.biblioteca.modelo.Livro;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Implementação concreta dos serviços da biblioteca.
 * Estende UnicastRemoteObject para ser um objeto remoto exportável.
 */
public class BibliotecaImpl extends UnicastRemoteObject implements Biblioteca {

    private final Map<String, Livro> acervo;

    public BibliotecaImpl() throws RemoteException {
        super();
        acervo = new ConcurrentHashMap<>();
        // Populando o acervo com alguns livros iniciais
        acervo.put("O Senhor dos Anéis", new Livro("O Senhor dos Anéis"));
        acervo.put("1984", new Livro("1984"));
        acervo.put("O Guia do Mochileiro das Galáxias", new Livro("O Guia do Mochileiro das Galáxias"));
        acervo.put("Dom Quixote", new Livro("Dom Quixote"));
        acervo.put("A Arte da Guerra", new Livro("A Arte da Guerra"));
    }

    @Override
    public synchronized List<String> listarLivrosDisponiveis() throws RemoteException {
        System.out.println("LOG: Recebida solicitação para listar livros disponíveis.");
        return acervo.values().stream()
                .filter(Livro::isDisponivel)
                .map(Livro::getTitulo)
                .collect(Collectors.toList());
    }

    @Override
    public synchronized boolean reservarLivro(String titulo, String usuario) throws RemoteException {
        System.out.println("LOG: Usuário '" + usuario + "' tentando reservar o livro '" + titulo + "'.");
        Livro livro = acervo.get(titulo);
        if (livro != null && livro.isDisponivel()) {
            livro.setDisponivel(false);
            livro.setUsuarioComLivro(usuario);
            System.out.println("LOG: Livro '" + titulo + "' reservado com sucesso para '" + usuario + "'.");
            return true;
        }
        System.out.println("LOG: Falha ao reservar '" + titulo + "'. Livro indisponível ou inexistente.");
        return false;
    }

    @Override
    public synchronized boolean devolverLivro(String titulo, String usuario) throws RemoteException {
        System.out.println("LOG: Usuário '" + usuario + "' tentando devolver o livro '" + titulo + "'.");
        Livro livro = acervo.get(titulo);
        // Garante que o livro existe, não está disponível e pertence ao usuário que está devolvendo.
        if (livro != null && !livro.isDisponivel() && usuario.equals(livro.getUsuarioComLivro())) {
            livro.setDisponivel(true);
            livro.setUsuarioComLivro(null);
            System.out.println("LOG: Livro '" + titulo + "' devolvido com sucesso por '" + usuario + "'.");
            return true;
        }
        System.out.println("LOG: Falha ao devolver '" + titulo + "'. Livro não encontrado ou não pertence ao usuário.");
        return false;
    }

    @Override
    public synchronized List<String> listarLivrosUsuario(String usuario) throws RemoteException {
        System.out.println("LOG: Solicitada a lista de livros para o usuário '" + usuario + "'.");
        List<String> livrosDoUsuario = new ArrayList<>();
        for (Livro livro : acervo.values()) {
            if (!livro.isDisponivel() && usuario.equals(livro.getUsuarioComLivro())) {
                livrosDoUsuario.add(livro.getTitulo());
            }
        }
        return livrosDoUsuario;
    }
}