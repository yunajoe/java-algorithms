package hackerrank.easy;

import java.math.BigInteger;
import java.util.Scanner;

public class BigNumber {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        BigInteger a = sc.nextBigInteger();
        BigInteger b = sc.nextBigInteger();
        BigInteger result1 = a.add(b);
        BigInteger result2 = a.multiply(b);
        System.out.println(result1);
        System.out.println(result2);

    }
}
