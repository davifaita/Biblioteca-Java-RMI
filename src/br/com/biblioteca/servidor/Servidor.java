package br.com.biblioteca.servidor;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.Naming;

public class Servidor {
    public static void main(String[] args) {
        try {
            // 1. Inicia o RMI Registry na porta 1099 (padrão)
            LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry iniciado.");

            // 2. Instancia a implementação do serviço
            BibliotecaImpl biblioteca = new BibliotecaImpl();

            // 3. Registra (bind) o objeto remoto no RMI Registry com um nome
            // O nome "rmi://localhost/BibliotecaService" é como o cliente encontrará o serviço.
            Naming.rebind("rmi://localhost/BibliotecaService", biblioteca);

            System.out.println("Servidor da Biblioteca está online e aguardando conexões.");
            System.out.println("Serviço registrado como 'BibliotecaService'.");

        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.toString());
            e.printStackTrace();
        }
    }
}