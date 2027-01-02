package com.databridge.exercises.day9_Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Arrays;

public class testArrays {
    public static final Logger log = LoggerFactory.getLogger(testArrays.class);
    public static void main(String[] args){
        BigDecimal[] numbers = {
                new BigDecimal("100.50"),
                new BigDecimal("250.25"),
                new BigDecimal("750.25"),
                new BigDecimal("1000.00"),
                new BigDecimal("125.00")
        };

        int[] num = {1,2,3,4,4,46,23,1331,21};

//        for(BigDecimal Number : numbers){
//            log.info("{}", Number);
//        }
        BigDecimal result = BigDecimal.ZERO;
        for(int i = 0; i<=numbers.length-1;i++){
//            log.info("{}",numbers[i]);
            result = result.add(numbers[i]);
        }
        log.info("result {}", result );
        log.info("{}", Arrays.toString(numbers));

        BigDecimal[] copyofArray = Arrays.copyOf(numbers,numbers.length);
        Arrays.sort(copyofArray);

        log.info("{}", Arrays.toString(copyofArray) );


        int index = Arrays.binarySearch(numbers, new BigDecimal("75.25"));
        int index2 = Arrays.binarySearch(numbers,new BigDecimal("177.00"));
        log.info("{} {}", index,index2);
        log.info("{}", Arrays.toString(numbers) );


        Arrays.toString(num);
        log.info("{}" , num);

        int[] copynums = Arrays.copyOf(num,num.length);
        log.info("copy of nums{}", copynums);

        Arrays.sort(copynums);
        log.info("sorted copynums {}", copynums);

    }
}
