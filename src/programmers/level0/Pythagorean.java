package programmers.level0;

import java.util.Scanner;

public class Pythagorean {
    public static void pythagorean(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int b_square = (int) Math.pow(a,2) - (int) Math.pow(b,2);
        System.out.println(b_square);
    }
}
