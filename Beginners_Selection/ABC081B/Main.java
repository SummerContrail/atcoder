package Beginners_Selection.ABC081B;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> numbers = new ArrayList<>();

        for(int i = 0; i < n; i++){
            int num = sc.nextInt();
            numbers.add(num);
        }

        int operationCount = 0;

        while (true) {
            boolean foundOdd = false;

            for (int num : numbers) {
                if (num % 2 != 0) {
                    foundOdd = true;
                    break;
                }
            }

            if (foundOdd) {
                break;
            } else {
                operationCount++;
                for (int i = 0; i < numbers.size(); i++) {
                    int currentNum = numbers.get(i);
                    numbers.set(i, currentNum / 2);
                }
            }
        }
        
        System.out.println(operationCount);
        sc.close();
    }
}
