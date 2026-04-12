package arraylist;

import java.util.Scanner;
import java.util.ArrayList;

public class DistinctNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
  	ArrayList<Integer> number = new ArrayList<>();
	System.out.print("Enter Numbers: (0 Should be Last): ");
        int value;
//        int duplicate = 0;
        do {
            value = input.nextInt();
            if (!(number.contains(value)) && value != 0) {
             	number.add(value);
		}
   //         else
   //         duplicate++;
	} while (value != 0);
       java.util.Collections.sort(number); // Now Sorted First Extra Step
       System.out.println("Distinct Numbers: "+number.toString());
       input.close();
    }
}