// Account.java
package com.bankaccount.account;

import com.bankaccount.deposit.Deposit;
import com.bankaccount.utils.Utils;
import com.bankaccount.withdrawal.Withdrawal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Account {
    private static Map<String, Double> users;    
    
    public static void createAccount(String name, String cpf, int birthdayYear) {
        /*
         * Cria a conta do usuário quando chamado
         * @params: String name - Nome completo do usuário
         * @params: String cpf - CPF no formato padrão (XXX.XXX.XXX-YY)
         * @params: int birthdayYear - Ano de nascimento do usuário
         * @returns: Nenhum 
         */
        final int INVALID_AGE_CODE = 0x000001;
        final int INVALID_CPF_CODE = 0x000010;
        if (!isValidCPF(cpf)) {
            Utils.print("Seu CPF não está no formato válido (XXX.XXX.XXX-YY)");
            System.exit(INVALID_CPF_CODE);
        }
        
        if (!isValidAge(birthdayYear)) {
            Utils.print("Você não tem a idade mínima... Saíndo");
            System.exit(INVALID_AGE_CODE);
        }
        Utils.println("Usuário cadastrado com sucesso, use o CPF: " + cpf + " para acesso futuro");
        Utils.println("Seu saldo é de: R$0.0");
        users = userStorage();
        users.put(cpf, 0.0);
    }    
    private static boolean isValidAge(int birthdayYear) {
        /*
         * Verifica se a idade do usuário é maior que 18 anos
         * @params: int birthdayYear - Ano de nascimento do usuário
         * @returns: boolean - Verdadeiro se a idade for maior que 18 anos, falso caso contrário
         */
        LocalDate localDate = LocalDate.now();
        int systemYear = localDate.getYear();
        return systemYear - birthdayYear > 18;
    }
    private static boolean isValidCPF(String user_cpf) {
        /*
         * Verifica se o CPF está no formato válido XXX.XXX.XXX-YY
         * @params: String user_cpf - CPF fornecido pelo usuário
         * @returns: boolean - Verdadeiro se o CPF estiver no formato válido, falso caso contrário
         */
        return user_cpf.matches("^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$");
    }
    public static Map<String, Double> userStorage() {
        if (users == null) {
            users = new HashMap<>();
        } 
        return Account.users;
    }
    public static void selectOption(int chooseOpt, Scanner scanner) {
        /*
         * Método para selecionar a opção desejada pelo usuário
         * @params: int chooseOpt - Opção escolhida pelo usuário
         * @params: Scanner scanner - Scanner aberto para leitura de dados
         * @returns: Nenhum
         */
        switch (chooseOpt) {
            case 1:
            try {
                // Criação da conta
                Utils.print("Digite seu nome completo: ");
                String name = Utils.readLine(scanner);
                Utils.print("Digite seu CPF (XXX.XXX.XXX-YY): ");
                String cpf = Utils.readLine(scanner);
                Utils.print("Digite seu ano de nascimento: ");
                String yearStr = Utils.readLine(scanner);
                int birthday = Integer.parseInt(yearStr.trim());
                Account.createAccount(name, cpf, birthday);
            } catch (Exception e) {
                Utils.print("Erro ao criar conta: " + e.getMessage());
            }
            break;
            case 2:
            try {
                // Depósito
                Utils.println("Digite a quantia a ser depositada: ");
                Utils.print("@ ");
                String amount = Utils.readLine(scanner);
                double value = Double.parseDouble(amount.trim());
                Utils.println("Digite seu CPF para autenticação (Digite 0 para criar uma conta): ");
                String userCPF = Utils.readLine(scanner);
                if (userCPF.equals("0")) {
                    Utils.println("Redirecionando para criação de conta...");
                    selectOption(1, scanner);
                }
                Deposit depositOp = new Deposit(userCPF, value);
                depositOp.deposit();
            } catch (Exception e) {
                Utils.print("Erro ao efetuar depósito: " + e.getMessage());
            }
            break;
            case 3:
            try {
                // Saque
                Utils.println("Digite a quantia a ser sacada: ");
                Utils.print("@ ");
                String amount = Utils.readLine(scanner);
                double value = Double.parseDouble(amount.trim());
                Utils.println("Digite seu CPF para autenticação (Digite 0 para criar uma conta): ");
                Utils.print("@ ");
                String userCPF = Utils.readLine(scanner);
                    if (userCPF.equals("0")) {
                        Utils.println("Redirecionando para criação de conta...");
                        selectOption(1, scanner);
                    }
                    Withdrawal withdrawalOp = new Withdrawal(userCPF, value);
                    withdrawalOp.withdraw();
                } catch (Exception e) {
                    Utils.print("Erro ao efetuar depósito: " + e.getMessage());
                }
                break;
                case 4:
                // Consulta de saldo
                try {
                    Withdrawal.getWithdrawal(userStorage());
                } catch (Exception e) {
                    Utils.print("Erro ao consultar saldo: " + e.getMessage());
                }                
                break;
                default:
                    throw new AssertionError();
            }
        }
    }