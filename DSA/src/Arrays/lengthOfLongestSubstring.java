package Arrays;

import java.util.HashMap;

public class lengthOfLongestSubstring {
      public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int maxLength = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        while(right < s.length()){
            char ch = s.charAt(right);
            while(map.containsKey(ch) && map.get(ch) >0){
                char chLeft = s.charAt(left);
                  map.put(chLeft, map.getOrDefault(chLeft, 0) - 1);
                if(map.get(chLeft)==0){
                    map.remove(chLeft);
                }

                left++;

            }
            map.put(ch, map.getOrDefault(ch,0)+1);
             maxLength = Math.max(maxLength,right - left+1);
            right++;

        }
        return maxLength;
    }
    
}
