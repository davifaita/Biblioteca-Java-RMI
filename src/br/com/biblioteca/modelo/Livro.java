package br.com.biblioteca.modelo;

import java.io.Serializable;

/**
 * Representa um livro no acervo da biblioteca.
 * A classe é Serializable para que, se necessário, possa ser transferida
 * em outros métodos RMI, embora neste projeto não seja o caso.
 */
public class Livro implements Serializable {
    private static final long serialVersionUID = 1L;
    private String titulo;
    private boolean disponivel;
    private String usuarioComLivro;

    public Livro(String titulo) {
        this.titulo = titulo;
        this.disponivel = true;
        this.usuarioComLivro = null;
    }

    // --- Getters e Setters ---
    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public String getUsuarioComLivro() {
        return usuarioComLivro;
    }

    public void setUsuarioComLivro(String usuarioComLivro) {
        this.usuarioComLivro = usuarioComLivro;
    }
}