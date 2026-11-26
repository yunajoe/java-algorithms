package hackerrank.easy;

import java.util.Scanner;

public class StringsIntroduction {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String A = sc.nextLine();
        String B = sc.nextLine();
        // 1
        int leng = A.length() + B.length();
        System.out.println(leng);


        // 2
        if (A.compareTo(B) > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        // 3.
        String changeWord1 = A.substring(0, 1).toUpperCase() + A.substring(1);
        String changeWord2 = B.substring(0, 1).toUpperCase() + B.substring(1);
        System.out.print(changeWord1 + " " + changeWord2);

    }
}