package codetree.novice_low;

import java.util.Scanner;

public class 세정수의최소값 {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        int min;
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        min = Math.min(a, Math.min(b,c));
        System.out.println(min);

    }
}
