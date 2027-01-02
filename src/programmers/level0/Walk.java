package programmers.level0;

import java.util.Arrays;

public class Walk {
    public int[] walk(String route){
        int east = 0;
        int north = 0;
        int[] answer = new int [2];

        for(int i=0; i<route.length(); i++){
         char direct = route.charAt(i);
         switch(direct){
             case 'N': {
                 north++;
                 break;
             }
             case 'S': {
                 north--;
                 break;
             }
             case 'E': {
                 east++;
                 break;
             }
             case 'W': {
                 east--;
                 break;
             }
          }
        }
        answer[0] = east;
        answer[1] = north;
        return answer;

    };

    public static void main(String[] args){
        Walk test = new Walk();
        int[] result = test.walk("NSSNEWWN");
        System.out.println(Arrays.toString(result));

    }
}
