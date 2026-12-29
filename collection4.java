import java.util.ArrayList;
import java.util.Scanner;

public class collection4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter space-separated integers: ");
        String input = sc.nextLine().trim();

        ArrayList<Integer> validNumbers = new ArrayList<>();
        boolean invalidInput = false;

        if (!input.isEmpty()) {
            String[] tokens = input.split("\\s+");
            for (String token : tokens) {
                try {
                    validNumbers.add(Integer.parseInt(token));
                } catch (NumberFormatException e) {
                    invalidInput = true;
                }
            }
        }
        
        if (invalidInput) {
            System.out.println("Note: Some non-integer inputs were ignored.");
        }

        if (validNumbers.isEmpty()) {
            System.out.println("No valid integers to calculate average.");
        } else {
            double sum = 0;
            for (int number : validNumbers) {
                sum += number;
            }
            double avg = sum / validNumbers.size();
            System.out.printf("Average: %.2f%n", avg);
        }

        sc.close();
    }
}

import java.util.*;
public class collection4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String a=sc.nextLine();
        String[] arr=a.split(" ");
        ArrayList<Integer> validnumber=new ArrayList<>();
        boolean Invalidinput=false;
        for(String num:arr){
            try{
                validnumber.add(Integer.parseInt(num));
            }catch(NumberFormatException e){
                Invalidinput=true;
            }
        }if(validnumber.isEmpty()){
            System.out.println("No valid integer to calculate average.");
        }else{
            double sum=0;
            for(int number:validnumber){
                sum+=number;
            }
            double avg=sum/validnumber.size();
            System.out.println("Average: "+avg);
        }
        sc.close();
    }
}

