package byweekly.test4;

import java.util.ArrayList;
import java.util.Arrays;

public class Words_length {
    public int solve(ArrayList<String> words){
        int n =words.size();
        int[] mask = new int[n];
        int[] len= new int[n];
        for(int i = 0; i < n; i++){
            String w = words.get(i);
            int m = 0;
            for(char c : w.toCharArray()){
                m |= 1 << (c - 'a');
            }
            mask[i] = m;
            len[i] = w.length();
        }
        int max = 0;
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if((mask[i] & mask[j]) == 0){
                    max = Math.max(max, len[i] * len[j]);
                }
              }
        }
        return max;
    }
    public static void main(String[] args) {
        String[] words = {"abcw","baz","foo","bar","xtfn","abcdef"};
        ArrayList<String> list = new ArrayList<>(Arrays.asList(words));

        Words_length obj = new Words_length();
        int result = obj.solve(list);
        System.out.println(result);
    }
}
