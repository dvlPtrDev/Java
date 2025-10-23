// Utils.java
package com.bankaccount.utils;

import java.util.Map;
import java.util.Scanner;

public class Utils {
    private static final Scanner sharedScanner = new Scanner(System.in);

    public static Scanner startScanner() {
        /*
         * Inicia um scanner para leitura de dados do console
         * @params: Nenhum
         * @returns: Scanner aberto para leitura
         */
        return sharedScanner;
    }

    public static void closeScanner(Scanner scanner) {
        /*
         * Fecha o scanner fornecido
         * @params: Scanner scanner - Scanner a ser fechado
         * @returns: Nenhum
         */
        if (scanner != null && scanner != sharedScanner) {
            scanner.close();
        }
    }

    public static String readLine() {
        /*
         * Lê uma linha no console - Usa o scanner compartilhado
         * @Params: Nenhum
         * @Return: String com toda a linha lida
         */
        return sharedScanner.nextLine();
    }
    /*
     * Dois métodos com sobrecarga para readLine
     */
    public static String readLine(Scanner scanner) {
        /*
         * Lê uma linha no console - Quando um scanner está disponível
         * @Params: Scanner scanner - scanner que deve ser usado
         * @Return: String com toda a linha lida
         */
        return scanner.nextLine();    
    }

    /*
     * 
     * Utils de IU
     * 
     */
    public static void println(String msg) {
        /* Imprime uma linha na tela e adiciona uma nova linha
         * Função que visa simplificar, organizar e reduzir a verbosidade do código
         * @params: String msg - Mensagem impressa
         * @return: Nenhum
         */
        System.out.println(msg);
    } 
    public static void print(String msg) {
        /* Imprime uma mensagem na tela sem adicionar nova linha
         * Função que visa simplificar, organizar e reduzir a verbosidade do código
         * @params: String msg - Mensagem impressa
         * @return: Nenhum
         */
        System.out.print(msg);
    }
    public static void welcomeMsg() {
        /*
         * Exibe uma mensagem de boas-vindas ao usuário
         * Objetivo: Separação de responsabilidades, limpeza da classe main e redução de verbosidade
         * @params: Nenhum
         * @return: Nenhum
         */
        println("Bem-vindo ao seu sistema bancário!");
        println("Qual operação deseja fazer? ");
        println("[1] Se cadastrar");
        println("[2] Depositar");
        println("[3] Efetuar saque");
        println("[4] Consultar saldo");
        print("@ ");
    } 
    public static void clearConsole() {
        /*
         * Limpa o console
         * Objetivo: Permitir reuso e organização da interface do usuário
         * @params: Nenhum
         * @return: Nenhum
         */
        print("\033[H\033[2J");
        // \033[h Move o cursor para a posição inicial
        // \033[2J limpa o conteúdo da tela
    }
    
    public static Double authentication(String CPF, Map<String, Double> userList) {
        for (Map.Entry<String, Double> entry : userList.entrySet()) { // Itera sobre cada key do map
            if (entry.getKey().equals(CPF)) { // Compara a chave (CPF) com o CPF fornecido
                return entry.getValue(); // Retorna o valor da chave (saldo)
            }
        }
        throw new IllegalArgumentException("CPF não encontrado.");
    }    

}
