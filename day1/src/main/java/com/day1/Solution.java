package com.day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import com.day1.domain.CountableNumber;

public class Solution{
    public static void main(String[] args){

        List<Integer> idNumbers = new ArrayList<>();
        CountableNumber num1 = new CountableNumber(0);
        CountableNumber num2 = new CountableNumber(0);
        CountableNumber num3 = new CountableNumber(0);


        try (Scanner scanner = new Scanner(new File("day1/src/main/resources/ids.txt"))) {
            //stored all ids in the idNumbers List
            while(scanner.hasNextLine()){
                idNumbers.add(Integer.valueOf(scanner.nextLine()));
            }

            while(!(idNumbers.isEmpty())){
                CountableNumber temp = new CountableNumber(idNumbers.get(0));
                for(Integer integer : idNumbers){
                    if(temp.getNumber() == integer){
                        temp.incrementCount();
                    }
                }

                if(temp.getCount() > num1.getCount()){
                    num3 = num2;
                    num2 = num1;
                    num1 = temp;
                } else if(temp.getCount() > num2.getCount()){
                    num3 = num2;
                    num2 = temp;
                } else if(temp.getCount() > num3.getCount()){
                    num3 = temp;
                }

                //removing all occurrences of a number from list that has already been counted
                idNumbers.removeAll(Collections.singletonList(temp.getNumber()));
            }
            int answer = num1.getNumber() * num2.getNumber() * num3.getNumber();
            System.out.println(answer);

            System.out.println(num1);
            System.out.println(num2);
            System.out.println(num3);

        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
     }
}