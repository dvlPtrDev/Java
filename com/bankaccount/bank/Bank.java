// Main.java
package com.bankaccount.bank;

import com.bankaccount.account.Account;
import com.bankaccount.utils.Utils;
import java.util.Scanner;

class Main {
    public static void main(String[] args) throws Exception {
        /*
         * Método principal da aplicação
         * Controla o fluxo principal do programa
         * Responsabilidades: Iniciar scanner, manipular a interface do usuário, chamar métodos conforme necessário
         */
        try {
            Utils.clearConsole();
            int choice;
            char keep_going;
            Scanner input = Utils.startScanner(); 
            do {
                Utils.welcomeMsg(); 
                choice = input.nextInt();
                Utils.readLine(input); // Limpa o buffer
                Account.selectOption(choice, input); // Solicita ao usuário qual tipo de operação deseja fazer e passa o scanner atual aberto
                Utils.print("Deseja repetir? [S/N] ");
                String ans = input.next();
                keep_going = ans.charAt(0);
                Utils.clearConsole();
            } while (keep_going == 'S' || keep_going == 's');
        } catch (Exception e) {
            Utils.print("Erro ao executar operação: " + e.getMessage());
            throw new Exception("Erro inesperado: ", e);
        }
    }
}
