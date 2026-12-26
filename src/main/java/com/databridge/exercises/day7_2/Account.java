package com.databridge.exercises.day7_2;

import java.math.BigDecimal;

public class Account {


    private String accountHolder;
    private String accountNumber;
    private String accountType;
    private BigDecimal balance;

    public Account(String accountHolder, String accountNumber, String accountType, BigDecimal balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        if(balance == null || balance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new NullPointerException("Balance should be a positive value");
        }
        this.balance = balance;
    }

    public String getAccountHolder(){
        return accountHolder;
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public String getAccountType(){
        return accountType;
    }
    public BigDecimal getBalance(){
        return balance;
    }


    @Override
    public String toString(){
        return "Account details"  +
                " account Holder : " + accountHolder +
                " account number : " +  accountNumber +
                " account type : " + accountType +
                " balance : " + balance +
                " } ";
    }



    public BigDecimal deposit(BigDecimal amount){
        if( amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount should be greater than zero");
        }
        else {
            balance = balance.add(amount);
            return balance;
        }

    }

    public BigDecimal withdraw(BigDecimal amount){
       if(amount == null){
           throw new IllegalArgumentException("Amount should not be null");
        }
        else if(amount.compareTo(balance)>0 ){
            throw new IllegalArgumentException("insufficient balance");
        }
        else if (amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("balance should more than 0");
        }

        balance = balance.subtract(amount);
        return balance;
    }

}
