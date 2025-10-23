// Withdrawal.java

package com.bankaccount.withdrawal;

import com.bankaccount.account.Account;
import com.bankaccount.utils.Utils;
import java.util.Map;

public class Withdrawal {
    /*
     * Atributos da classe
     * CPF do usuário que vai sacar
     * Valor do saque
     * Lista (map) CPF - Saldo
     */
    private final String userCPF;
    private final double amount;
    private final Map<String, Double> userList;

    public Withdrawal(String userCPF, double amount) {
        /*
         * Construtor da classe
         * Inicializa ou recebe a lista
         * Recebe o CPF e valor do saque
         */
        this.userList = Account.userStorage();
        this.userCPF = userCPF;
        this.amount = amount;
    }

    public void withdraw() {
        /*
         * Método para realizar o saque
         * Usa o CPF para autenticar e tenta debitar <this.amount> do saldo atual obtido pelo mapa
         * @params: Nenhum
         * @returns: Nenhum  
         */
        Double currentBalance = userList.get(this.userCPF);
        if (currentBalance != null) {
            if (currentBalance >= this.amount) {
                try {
                    double newBalance = currentBalance - this.amount;
                    userList.put(this.userCPF, newBalance);
                    Utils.print("Saque de R$" + this.amount + " realizado com sucesso. Novo saldo: R$ " + newBalance + "\n");
                } catch (Exception e) {
                    throw new RuntimeException("Erro ao processar o saque: " + e.getMessage(), e);
                }
            } else {
                throw new IllegalArgumentException("Saldo insuficiente para saque.");
            }
        } else {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }
    }
    public static void getWithdrawal(Map<String, Double> list) {
        /*
         * Método pertencente a classe para consultar o saldo
         * @params: Map<string, Double> list - Mapa de usuário - saldo \
         * @returns: Nenhum
         */
        Utils.println("Digite seu CPF para autenticação: ");
        Utils.print("@ ");
        String userCPF = Utils.readLine();
        try {
            Double availableBalance = list.get(userCPF);
            if (availableBalance != null) {
                Utils.println("Seu saldo disponível é: R$" + availableBalance);
            } else {
                Utils.println("CPF não encontrado. Deseja tentar novamente? [S/N]");
                char option = Utils.readLine().charAt(0);
                if (option == 'S' || option == 's') {
                    Account.selectOption(4, Utils.startScanner()); // Chama o método novamente para tentar de novo
                } else {
                    Utils.println("Operação de saque cancelada.");
                    throw new IllegalArgumentException("Saque cancelado pelo usuário.");
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao autenticar o usuário: " + e.getMessage(), e);
        }
    }
}
