package com.databridge.exercises.day8_Strings;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TransactionMessageDemo {
    public static  final Logger log =  LoggerFactory.getLogger(TransactionMessageDemo.class);
    public static void main(String[] args){


        //Transaction ID: TXN101 | Account: 1001 | Status: SUCCESS
        StringBuilder message = new StringBuilder();
        message.append("Transaction ID: TXN101");
        message.append(" | Account: 1001");
        message.append(" | Status: SUCCESS");
        log.info("{}", message);
//        System.out.println(message.length());
//        System.out.println(message.capacity());


        message.insert(10, "Hello");
        message.replace(10,15,"Duccount");
        message.delete(34,45);
        log.info("{}", message);
        message.reverse();
        log.info("{}", message);

        String message1 = message.toString();
        log.info("{}", message1);


//        TXN101-SUCCESS
//        TXN102-PENDING
//        TXN103-FAILED
//        TXN104-SUCCESS
//        TXN105-PENDING


        String[] transaction = {"TXN101", "TXN102", "TXN103","TXN104","TXN105"} ;
        String[] status = {"SUCCESS", "PENDING", "FAILED", "SUCCESS", "PENDING"};
        String result = "";

        for(int i = 0; i<transaction.length;i++){
           result = result + transaction[i] +"-"+ status[i] + "\n";

        }

        log.info("{}", result);



        StringBuilder newMessage = new StringBuilder();

        for(int i = 0; i<transaction.length; i++){
            newMessage.append(transaction[i])
            .append("-")
            .append(status[i])
            .append("\n");
        }
        log.info(" StringBuilder output - {}", newMessage);

        StringBuilder transactionID = new StringBuilder("TXN12345");
        transactionID.reverse();
        log.info("{}", transactionID);


        String transactionIID = "TXN12345";
        String result1 = "";

        for(int i=transactionIID.length()-1;i>=0; i--){
            result1 =  result1 + transactionIID.charAt(i);

        }
        log.info("{}",result1);



    }
}
