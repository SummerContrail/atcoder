package Beginners_Selection.ABC087B;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        //input
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        int X = sc.nextInt();
        int totalCount = 0;

        //logic
        for(int a = 0; a <= A; a++) {
            for(int b = 0; b <= B; b++) {
                for(int c = 0; c <= C; c++) {
                    int sum = 500 * a + 100 * b + 50 * c;
                    if (sum == X) {
                        totalCount++;
                    }
                }
            }
        }

        //output && closing
        System.out.println(totalCount);
        sc.close();
    }
}