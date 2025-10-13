package Beginners_Selection.ABC088B;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        //input
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        int N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            int num = sc.nextInt();
            numbers.add(num);
        }

        //logic
        numbers.sort(Collections.reverseOrder());
        ArrayList<Integer> Alice = new ArrayList<>();
        ArrayList<Integer> Bob = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            if (i % 2 == 0) {
                Alice.add(numbers.get(i));
            } else {
                Bob.add(numbers.get(i));
            }
        }

        int sum_A = 0;
        int sum_B = 0;
        for (int number : Alice) {
            sum_A += number;
        }
        for (int number : Bob) {
            sum_B += number;
        }

        int difference = sum_A - sum_B;
        //output
        System.out.println(difference);

        //closing
        sc.close();
    }
}
