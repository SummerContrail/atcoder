package Beginners_Selection.ABC085B;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        //input
        int N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            int num = sc.nextInt();
            numbers.add(num);
        }
        numbers.sort(null);

        //logic
        Set<Integer> UniqueNumbers = new HashSet<>(numbers);
        int count = UniqueNumbers.size();

        //output
        System.out.println(count);
        sc.close();
    }
}