package codetree.novice_low;

import java.util.Scanner;

public class 일부터N까지출력 {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for(int i=1; i<=num; i++){
            System.out.print(i + " ");
        }
    }
}
