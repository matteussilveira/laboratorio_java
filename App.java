package com.example;

import java.util.Scanner; // 1. Importa a classe Scanner

public class App {
    public static void main(String[] args){
        // 2. Cria o objeto Scanner para ler o que é digitado no teclado
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o seu nome: ");
        // 3. Lê a linha de texto digitada pelo usuário
        String userName = scanner.nextLine();

        // 4. Chama o método passando o nome digitado
        printWelcomeMessage(userName);

        // 5. Fecha o scanner para liberar memória
        scanner.close();
    }
    private static void printWelcomeMessage(String userName){
        System.out.println("Bem-vinda(o), " + userName + "!");
    }
}

/* Esse programa foi feito
 na aula 02 no dia 19/08  */
