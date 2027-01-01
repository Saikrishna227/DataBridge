package com.databridge.exercises.day8_Strings;

public class AccountStrings {
    public static void main(String[] args){
        String accountHolder = " rahul kumar ";
        System.out.println(accountHolder);

        //1. Remove leading and trailing whitespace
        accountHolder = accountHolder.trim();
        System.out.println(accountHolder);

        // /2. Convert the name to proper uppercase.
        accountHolder = accountHolder.toUpperCase();
        System.out.println(accountHolder);
        // 3. Check whether the cleaned name contains "KUMAR".
        System.out.println(accountHolder.contains("KUMAR"));

        // 4. Print the final result.
        System.out.println(accountHolder);


    }

}
