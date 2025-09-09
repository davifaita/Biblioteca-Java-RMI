package br.com.biblioteca.cliente;

import br.com.biblioteca.interfaces.Biblioteca;

import java.rmi.Naming;
import java.util.List;
import java.util.Scanner;

public class ClienteBiblioteca {
    public static void main(String[] args) {
        try {
            // Procura pelo serviço remoto no RMI Registry
            Biblioteca biblioteca = (Biblioteca) Naming.lookup("rmi://localhost/BibliotecaService");
            System.out.println("Conectado ao servidor da Biblioteca!\n");

            Scanner scanner = new Scanner(System.in);
            System.out.print("Por favor, digite seu nome de usuário: ");
            String nomeUsuario = scanner.nextLine();
            System.out.println("Bem-vindo(a), " + nomeUsuario + "!");

            int escolha = 0;
            while (escolha != 5) {
                exibirMenu();
                try {
                    escolha = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("\nOpção inválida. Por favor, digite um número.");
                    continue;
                }

                switch (escolha) {
                    case 1:
                        List<String> disponiveis = biblioteca.listarLivrosDisponiveis();
                        System.out.println("\n--- Livros Disponíveis ---");
                        if (disponiveis.isEmpty()) {
                            System.out.println("Nenhum livro disponível no momento.");
                        } else {
                            disponiveis.forEach(System.out::println);
                        }
                        break;

                    case 2:
                        System.out.print("Digite o título do livro que deseja reservar: ");
                        String tituloReservar = scanner.nextLine();
                        if (biblioteca.reservarLivro(tituloReservar, nomeUsuario)) {
                            System.out.println("Livro '" + tituloReservar + "' reservado com sucesso!");
                        } else {
                            System.out.println("Não foi possível reservar o livro. Título inválido ou livro indisponível.");
                        }
                        break;

                    case 3:
                        System.out.print("Digite o título do livro que deseja devolver: ");
                        String tituloDevolver = scanner.nextLine();
                        if (biblioteca.devolverLivro(tituloDevolver, nomeUsuario)) {
                            System.out.println("Livro '" + tituloDevolver + "' devolvido com sucesso!");
                        } else {
                            System.out.println("Não foi possível devolver o livro. Verifique o título ou se o livro está realmente com você.");
                        }
                        break;

                    case 4:
                        List<String> meusLivros = biblioteca.listarLivrosUsuario(nomeUsuario);
                        System.out.println("\n--- Meus Empréstimos ---");
                        if (meusLivros.isEmpty()) {
                            System.out.println("Você não possui nenhum livro emprestado.");
                        } else {
                            meusLivros.forEach(System.out::println);
                        }
                        break;

                    case 5:
                        System.out.println("Obrigado por usar a biblioteca. Até logo!");
                        break;

                    default:
                        System.out.println("\nOpção inválida. Tente novamente.");
                        break;
                }
                System.out.println(); // Linha em branco para espaçamento
            }
            scanner.close();

        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.toString());
            System.err.println("Verifique se o servidor está em execução e acessível.");
            e.printStackTrace();
        }
    }

    private static void exibirMenu() {
        System.out.println("---------- MENU DA BIBLIOTECA ----------");
        System.out.println("1. Listar livros disponíveis");
        System.out.println("2. Reservar um livro");
        System.out.println("3. Devolver um livro");
        System.out.println("4. Listar meus empréstimos");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");
    }
}