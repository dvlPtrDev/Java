package com.bankaccount.bank;

import com.bankaccount.account.Account;
import com.bankaccount.utils.Utils;
import java.util.Scanner;

class Bank {
    public static void main(String[] args) throws Exception {
        try {
            Utils.clearConsole();
            int choice;
            char keep_going;
            Scanner input = Utils.startScanner(); 
            do {
                Utils.welcomeMsg(); // Mensagem de boas-vindas movida para utils por organização e legibilidade do código

                choice = input.nextInt();
                Utils.readLine(input); // Limpa o buffer
                Account.selectOption(choice, input); // Solicita ao usuário qual tipo de operação deseja fazer e passa o scanner atual aberto
                Utils.print("Deseja repetir? [S/N] ");
                String ans = input.next();
                keep_going = ans.charAt(0);
                Utils.clearConsole();
            } while (keep_going == 'S' || keep_going == 's');
            // Do not close the shared scanner
        } catch (Exception e) {
            Utils.print("Erro ao executar operação: " + e.getMessage());
            throw new Exception("Erro inesperado: ", e);
        }
    }
            
    
}
