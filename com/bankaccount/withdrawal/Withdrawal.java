package com.bankaccount.withdrawal;

import com.bankaccount.account.Account;
import java.util.Map;

public class Withdrawal {

    private final String userCPF;
    private final double amount;
    private final Map<String, Double> userList;

    public Withdrawal(String userCPF, double amount) {
        this.userList = Account.userStorage();
        this.userCPF = userCPF;
        this.amount = amount;
    }

    public void withdraw() {
        Double currentBalance = userList.get(this.userCPF);
        if (currentBalance != null) {
            if (currentBalance >= this.amount) {
                double newBalance = currentBalance - this.amount;
                userList.put(this.userCPF, newBalance);
            } else {
                throw new IllegalArgumentException("Saldo insuficiente para saque.");
            }
        } else {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }
    }
}
