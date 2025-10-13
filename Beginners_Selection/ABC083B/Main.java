package Beginners_Selection.ABC083B;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        //input
        int N = sc.nextInt();
        int A = sc.nextInt();
        int B = sc.nextInt();
        int totalCount = 0;

        //logic
        for(int i = 0; i <= N; i++) {
            int digit5 = i / 10000;
            int digit4 = (i % 10000) / 1000;
            int digit3 = (i % 1000) / 100;
            int digit2 = (i % 100) / 10;
            int digit1 = i % 10;
            int sum = digit5 + digit4 + digit3 + digit2 + digit1;
            if(A <= sum && sum <= B) {
                totalCount += i;
            }
        }
        //output && closing
        System.out.println(totalCount);
        sc.close();
    }
}
