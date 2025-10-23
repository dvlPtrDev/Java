package com.bankaccount.deposit;

import com.bankaccount.account.Account;
import com.bankaccount.utils.Utils;
import java.util.Map;

public class Deposit {
    private final Map<String, Double> userList;
    private final String userCPF;
    private final double amount;

    public Deposit(String userCPF, double amount) {
        this.userList = Account.userStorage(); // Pega o mapa de usuários da classe Accounts
        this.userCPF = userCPF;
        this.amount = amount;
    }
    public void deposit() {
        // Autentifica o CPF com base no CPF fornecido 
        Double currentBalance = Utils.authentication(this.userCPF, this.userList);
        if (currentBalance != null) {
            double newBalance = currentBalance + this.amount;
            this.userList.put(this.userCPF, newBalance); // Atualiza chave: valor
            Utils.println("Depósito realizado com sucesso! Novo saldo: R$" + newBalance);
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