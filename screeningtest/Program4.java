package screeningtest;

import java.util.*;

public class Program4 {
    
    public static Map<Integer, Integer> countMultiples(int[] numbers) {
    	
        Map<Integer, Integer> result = new HashMap<>();
        
        for (int i = 1; i <= 9; i++) {
            result.put(i, 0);
        }
        
        
        for (int divisor = 1; divisor <= 9; divisor++) {
        	
            int count = 0;
            for (int num : numbers) {
                if (num % divisor == 0) {
                    count++;
                }
            }
            result.put(divisor, count);
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        int[] input = {1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30};
        
        Map<Integer, Integer> output = countMultiples(input);
        
        System.out.println("Input: " + Arrays.toString(input));
        System.out.println("Output:");
        for (int i = 1; i <= 9; i++) {
            System.out.println(" " + i + ": " + output.get(i));
        }
    }
}
