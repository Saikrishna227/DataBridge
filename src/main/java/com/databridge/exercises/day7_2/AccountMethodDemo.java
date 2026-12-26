package com.databridge.exercises.day7_2;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

public class AccountMethodDemo {
    private static final Logger log = LoggerFactory.getLogger(AccountMethodDemo.class);

    public static void main(String[] args) {
        Account input = null;
        Account output = null;
        AccountMethodDemo demo = new AccountMethodDemo();

        try {
             input = new Account("John Doe", "123456789", "Savings", new BigDecimal("1000.0"));
             output= demo.createAccount(input);
             log.info("Account created {}", output);
        }
        catch (NullPointerException np){
            log.error("unable to create the obj {}" , np.getMessage());
        }

        if(input != null) {
            try {
                BigDecimal duringDeposit = input.deposit(new BigDecimal("500"));
                log.info("after deposit : {} ", duringDeposit);
            } catch (IllegalArgumentException e) {
                log.error("caught exception {}", e.getMessage());
            }
            try {
                BigDecimal deposit = input.deposit(new BigDecimal("-500"));
                log.info("Available balance {} ", deposit);
            } catch (IllegalArgumentException e) {
                log.error("caught exception " + e.getMessage());
            }
            try {
                BigDecimal deposit1 = input.deposit(null);
            } catch (IllegalArgumentException e) {
                log.error("caught exception {}", e.getMessage());
            }

            try {
                BigDecimal withdrwal = input.withdraw(null);
            } catch (IllegalArgumentException e) {
                log.error("caught exception in withdraw {}", e.getMessage());
            }

            try {
                BigDecimal withdrwal = input.withdraw(new BigDecimal("-100"));
            } catch (IllegalArgumentException e) {
                log.error("caught exception in withdraw {}", e.getMessage());
            }
            try {
                BigDecimal withdrwal = input.withdraw(new BigDecimal("-1100"));
                log.info("avaialble balance after 1100 withdrawal {}", withdrwal);
            } catch (IllegalArgumentException e) {
                log.error("caught exception in withdraw {}", e.getMessage());
            }
            try {
                BigDecimal withdrwal = input.withdraw(new BigDecimal("1000"));
                log.info("amount withdrawn {}" , withdrwal);
            } catch (IllegalArgumentException e) {
                log.error("caught exception in withdraw {}", e.getMessage());
            }
            try {
                BigDecimal withdrwal = input.withdraw(new BigDecimal("200"));
                log.info("Available balance after 200 withdrawal {}", withdrwal);
            } catch (IllegalArgumentException e) {
                log.error("caught exception in withdraw {}", e.getMessage());
            }
            try {
                BigDecimal withdrwal = input.withdraw(new BigDecimal("300"));
                log.info("Available balance after 300 withdrawal {}", withdrwal);

            } catch (IllegalArgumentException e) {
                log.error("caught exception in withdraw {}", e.getMessage());
            }
        }




    }
    public Account createAccount(Account input){
        Account created = input;
        log.info("inside create account {} ", created);
        return created ;
    }
}