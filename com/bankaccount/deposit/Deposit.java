// Deposit.java
package com.bankaccount.deposit;

import com.bankaccount.account.Account;
import com.bankaccount.utils.Utils;
import java.util.Map;

public class Deposit {
    /*
     * Atributos da classe
     * Mapa de usuários
     * CPF do usuário que vai depositar
     * Valor do depósito
     */
    private final Map<String, Double> userList;
    private final String userCPF;
    private final double amount;
    
    public Deposit(String userCPF, double amount) {
        /*
         * Construtor da classe
         * Inicializa ou recebe a lista
         * Recebe o CPF e valor do depósito
         */
        this.userList = Account.userStorage(); // Pega o mapa de usuários da classe Accounts
        this.userCPF = userCPF;
        this.amount = amount;
    }
    public void deposit() {
        /*
         * Método para realizar o depósito
         * Usa o CPF para autenticar e tenta creditar <this.amount> ao saldo atual obtido pelo mapa
         * @params: Nenhum
         * @returns: Nenhum  
         */ 
        Double currentBalance = Utils.authentication(this.userCPF, this.userList);
        if (currentBalance != null) { 
            try {
                double newBalance = currentBalance + this.amount;
                this.userList.put(this.userCPF, newBalance); // Atualiza chave: valor
                Utils.println("Depósito realizado com sucesso! Novo saldo: R$" + newBalance);
            } catch (Exception e) {
                throw new RuntimeException("Erro ao processar o depósito: " + e.getMessage(), e);
            }
        } else {
            Utils.println("CPF não encontrado. Depósito não realizado. Deseja tentar novamente? [S/N]");
            char option = Utils.readLine().charAt(0);
            if (option == 'S' || option == 's') {
                Account.selectOption(2, Utils.startScanner()); // Chama o método novamente para tentar de novo
            } else {
                Utils.println("Operação de depósito cancelada.");
                throw new IllegalArgumentException("Depósito cancelado pelo usuário.");
            }

        }
    }
}