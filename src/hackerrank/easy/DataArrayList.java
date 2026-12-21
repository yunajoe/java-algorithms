package hackerrank.easy;

import java.util.ArrayList;
import java.util.Scanner;

public class DataArrayList {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for(int i = 0; i < num; i++) {

            int cnt = sc.nextInt();

            ArrayList<Integer> line = new ArrayList<>();

            for(int j = 0; j < cnt; j++) {
                line.add(sc.nextInt());
            }

            list.add(line);
        }

        int num2 = sc.nextInt();

        for(int i = 0; i < num2; i++) {

            int y = sc.nextInt();
            int x = sc.nextInt();

            if(x <= list.get(y - 1).size()) {
                int value = list.get(y - 1).get(x - 1);
                System.out.println(value);
            } else {
                System.out.println("ERROR!");
            }
        }

        sc.close();
    }
}
