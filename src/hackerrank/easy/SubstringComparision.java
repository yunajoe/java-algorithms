package hackerrank.easy;

public class SubstringComparision {
    public static String getSmallestAndLargest(String s, int k) {
        // Complete the function
        // 'smallest' must be the lexicographically smallest substring of length 'k'
        // 'largest' must be the lexicographically largest substring of length 'k'
        String smallest = s.substring(0, k);
        String largest = s.substring(0, k);

        for(int i=0; i<=s.length()-k; i++){
            String subStr = s.substring(i, i+k);
            if(subStr.compareTo(smallest) < 0){
                smallest = subStr;
            }
            if(subStr.compareTo(largest) > 0){
                largest = subStr;
            }
        }

        return smallest + "\n" + largest;
    }
}
