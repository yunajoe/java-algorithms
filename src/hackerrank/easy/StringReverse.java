package hackerrank.easy;

import java.util.Scanner;

public class StringReverse {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s = new Scanner(System.in);
        String input = s.nextLine();
        for(int i=0; i<input.length() / 2; i++){
            char char1 = input.charAt(i);
            char char2 = input.charAt(input.length() - 1 - i);
            if(char1 != char2){
                System.out.println("No");
                return;
            }
        }
        System.out.println("Yes");

    }
}
