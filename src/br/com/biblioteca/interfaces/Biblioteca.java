package br.com.biblioteca.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Interface remota que define os serviços da biblioteca.
 */
public interface Biblioteca extends Remote {

    /**
     * Retorna uma lista com os títulos de todos os livros atualmente disponíveis.
     * @return Uma lista de Strings com os títulos.
     * @throws RemoteException Se ocorrer um erro de comunicação.
     */
    List<String> listarLivrosDisponiveis() throws RemoteException;

    /**
     * Tenta reservar um livro para um determinado usuário.
     * @param titulo O título do livro a ser reservado.
     * @param usuario O nome do usuário que está reservando.
     * @return true se o livro foi reservado com sucesso, false caso contrário (ex: livro indisponível).
     * @throws RemoteException Se ocorrer um erro de comunicação.
     */
    boolean reservarLivro(String titulo, String usuario) throws RemoteException;

    /**
     * Devolve um livro que estava emprestado a um usuário.
     * @param titulo O título do livro a ser devolvido.
     * @param usuario O nome do usuário que está devolvendo.
     * @return true se o livro foi devolvido com sucesso, false caso contrário (ex: livro não encontrado ou não estava com o usuário).
     * @throws RemoteException Se ocorrer um erro de comunicação.
     */
    boolean devolverLivro(String titulo, String usuario) throws RemoteException;

    /**
     * Lista todos os livros que estão atualmente emprestados a um usuário específico.
     * @param usuario O nome do usuário para consulta.
     * @return Uma lista de Strings com os títulos dos livros emprestados ao usuário.
     * @throws RemoteException Se ocorrer um erro de comunicação.
     */
    List<String> listarLivrosUsuario(String usuario) throws RemoteException;
}