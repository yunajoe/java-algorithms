package hackerrank.easy;

import java.util.ArrayList;
import java.util.Scanner;

public class List {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner s = new Scanner(System.in);
        int num1 = s.nextInt();
        java.util.List<Integer> arr = new ArrayList<>();
        for(int i=0; i<num1; i++){
            arr.add(s.nextInt());
        }
        int num2 = s.nextInt();
        for(int j=0; j<num2; j++){
            String type = s.next();
            if(type.equals("Insert")){
                arr.add(s.nextInt(), s.nextInt());
            }else{
                arr.remove(s.nextInt());
            }
        }
        for(int i=0; i<arr.size(); i++){
            System.out.print(arr.get(i) + " ");
        }
    }
}
