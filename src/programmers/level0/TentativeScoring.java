package programmers.level0;

import java.util.Arrays;

public class TentativeScoring {
    public String[] tentativeScoring(int[] numbers, int[] our_score, int[] score_list) {
        int leng = numbers.length;
        String[] result = new String[leng];
        for(int i=0; i<leng; i++){
            if(our_score[i] == score_list[numbers[i] -1] ){
                result[i] = "Same";
            }else{
                result[i] = "Different";
            }
        }
        return result;
    }
    public static void main(String[] args){
        TentativeScoring test = new TentativeScoring();
        String[] result = test.tentativeScoring(new int[]{1}, new int[]{80}, new int[]{80, 90, 100});
        System.out.print(Arrays.toString(result));

    }
}
