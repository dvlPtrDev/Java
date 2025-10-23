cd ~/Documents/java
javac -d com/bankaccount/bin com/bankaccount/account/Account.java com/bankaccount/bank/Bank.java com/bankaccount/utils/Utils.java com/bankaccount/deposit/Deposit.java
java -cp com/bankaccount/bin com.bankaccount.bank.Bank
