package programmers.level0;

import java.util.Arrays;

public class GarageCleaning {
    // storage =  ["pencil", "pencil", "pencil", "book"]
    // num = [2,4,3,1]
    public String garageCleaning(String[] storage, int[] num){
        int num_item = 0; // 중복이 없는 창고 제품 갯수
        String[] clean_storage = new String[storage.length]; // 중복이 없는 창고 제품 이름
        int[] clean_num = new int[num.length]; // 중복이 없는 창고 제품의 갯수

        for(int i=0; i<storage.length; i++){
            int clean_idx = -1; // 현재[i]의 제품이 clean_storage에 있는지 여부
            for(int j=0; j<num_item; j++){
               if(storage[i].equals(clean_storage[j])){
                   clean_idx = j;
                   break;
               }
            }
            if(clean_idx == -1){
                clean_storage[num_item] = storage[i];
                clean_num[num_item] = num[i];
                num_item += 1;
            }else{
                clean_num[clean_idx] += num[i];
            }
        }
        int num_max = -1;
        String answer = "";
        for(int i=0; i<num_item; i++){
            if(clean_num[i] > num_max){
                num_max = clean_num[i];
                answer = clean_storage[i];
            }
        }
        return answer;
    };

    public static void main(String[] args){
        GarageCleaning test = new GarageCleaning();
        String result = test.garageCleaning(new String[]{"pencil", "pencil", "pencil", "book"}, new int[]{2,4,3,1});
        System.out.print(result);
    }
}

