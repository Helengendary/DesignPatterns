package br.pucpr.usuario;

import java.util.ArrayList;
import java.util.Objects;

import br.pucpr.usuario.User;
import br.pucpr.usuario.Theme;

// OLHAR README

public class UsuarioPrinter {

    public void print(ArrayList<User> users, boolean maskCpf, boolean alignRight, Theme theme) {
        if (users == null || users.isEmpty()) {
            System.out.println("ERRO: Lista de usuários vazia ou nula.");
            return;
        }

        StringBuilder sb = nomesFormatados(users, theme, maskCpf);

         //Espaçamento
        if (alignRight) {
            var lines = sb.toString().split("\n");
            for (var line : lines) {
                System.out.println("                    " + line);
            }
        } else {
            System.out.print(sb);
        }
    }

    StringBuilder nomesFormatados(ArrayList<User> users, Theme theme, boolean maskCpf) {
        // Configuração da borda (tema e tamanho)
        final var borderChar = theme.getBorderChar();
        final var BORDER_WIDTH = 74;

        // Imprime a borda superior e cabeçalho
        var sb = new StringBuilder();
        sb.repeat(borderChar, BORDER_WIDTH).append("\n");
        sb.append(String.format("| %-5s | %-20s | %-22s | %-14s |\n", "ID", "NOME", "EMAIL", "CPF"));
        sb.repeat(borderChar, BORDER_WIDTH).append("\n");


        for (var user : users) {
            if (user != null) {
                sb.append(String.format("| %-5s | %-20s | %-22s | %-14s |\n", 
                    formatarID(user.id()),  
                    formatarNome(user.nome()), 
                    formatarEmail(user.email()), 
                    formatarCpf(user.cpf(), maskCpf))
                );
            }
        }

        //Borda inferior
        sb.repeat(borderChar, BORDER_WIDTH).append("\n");

    
        return sb;
    }
    
    
    // Formatar nome para exibir "NÃO INFORMADO" se estiver vazio ou nulo, e truncar nomes longos com "..."
    private static String formatarNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            return "NÃO INFORMADO";
        } else if (nome.length() > 20) {
            return nome.substring(0, 17) + "...";
        }
        return nome;
    }

    //Foarmata para saber se é um email válido, caso não seja, retorna "INVALIDO"
    private static String formatarEmail(String email) {
        if (email == null || !email.contains("@")) {
            return "INVALIDO";
        }
        return email;
    }
    
    // Formata o CPF para esconder ou não os números do meio, dependendo do valor de maskCpf. Se o CPF for inválido, retorna "CPF INVALIDO".
    private static String formatarCpf(String cpf, boolean maskCpf) {
        if (cpf == null || cpf.length() != 11) {
            return "CPF INVALIDO";
        }
        if (maskCpf) {
            return "***." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-**";
        } else {
            return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-" + cpf.substring(9, 11);
        }
    }

    // formata o ID para exibir "0" se for nulo
    private static String formatarID(Long id) {
        return id != null ? id.toString() : "0";
    }

    public static void main(String[] args) {
        var usuarios = new ArrayList<User>();
        usuarios.add(new User(101L, "Carlos Eduardo de Souza", "carlos.souza@email.com", "12345678901"));
        usuarios.add(new User(102L, "Ana Maria Silva", "ana.silva@email.com", "98765432100"));
        usuarios.add(new User(103L, "João Pedro de Alcântara Bragança", "joao.pedro@email.com", "45678912345"));
        usuarios.add(new User(104L, "Mariana Costa", "marianacosta.email.com", "11122233344"));
        usuarios.add(new User(105L, "Lucas Mendes", "lucas@email.com", "12345"));
        usuarios.add(new User(106L, "", "beatriz@email.com", "55566677788"));

        var printer = new UsuarioPrinter();
        printer.print(usuarios, true, false, Theme.DARK);
    }
}