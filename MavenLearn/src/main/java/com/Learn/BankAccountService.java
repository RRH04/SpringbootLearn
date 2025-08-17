package com.Learn;// BankAccountService.java
import java.util.HashMap;
import java.util.Map;

public class BankAccountService {

    private Map<String, BankAccount> accounts = new HashMap<>();

    /**
     * 开户
     */
    public BankAccount createAccount(String accountId, String ownerName, double initialBalance) {
        if (accounts.containsKey(accountId)) {
            throw new IllegalArgumentException("账户已存在: " + accountId);
        }
        BankAccount account = new BankAccount(accountId, ownerName, initialBalance);
        accounts.put(accountId, account);
        return account;
    }

    /**
     * 根据账户ID查询账户
     */
    public BankAccount getAccount(String accountId) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            throw new IllegalArgumentException("账户不存在: " + accountId);
        }
        return account;
    }

    /**
     * 存款
     */
    public void deposit(String accountId, double amount) {
        BankAccount account = getAccount(accountId);
        account.deposit(amount);
    }

    /**
     * 取款
     */
    public void withdraw(String accountId, double amount) {
        BankAccount account = getAccount(accountId);
        account.withdraw(amount);
    }

    /**
     * 转账
     */
    public void transfer(String fromAccountId, String toAccountId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("转账金额必须大于0");
        }
        BankAccount fromAccount = getAccount(fromAccountId);
        BankAccount toAccount = getAccount(toAccountId);

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
    }

    /**
     * 获取账户数量（用于测试）
     */
    public int getAccountCount() {
        return accounts.size();
    }
}