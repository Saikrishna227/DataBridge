package com.databridge.exercises.day8_Strings;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Palindromee {
    public static final Logger log = LoggerFactory.getLogger(Palindromee.class);
    public static void main(String[] args) {
        //palindrome
//    String name = "MADAM";
//    String reverse = "";
//
//    for(int i = name.length()-1; i>=0;i-- ){
//        reverse = reverse + name.charAt(i);
//
//    }
//        log.info(reverse);
//
//    if(name.equals(reverse)){
//        log.info("its palindrome");
//    }
//    else{
//    log.error("its not palindrome");
//    }

    //repeat of chars
    String word = "TXN112233";
    int count =0;
    String repeat = "";

    for(int i = 0; i<=word.length()-1;i++){
        for(int j = 0; j<= word.length()-1;j++){
            if(word.charAt(i) == word.charAt(j)){

                count++;

            }

        }
        log.info(" {}", repeat + " = " + count);
        count = 0;

    }
    }
}
