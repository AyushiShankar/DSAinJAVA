package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class groupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0) return new ArrayList<>(){};
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i = 0; i < strs.length;i++){
char [] ch = strs[i].toCharArray();
Arrays.sort(ch);
String key = new String(ch);
map.putIfAbsent(key, new ArrayList<>());
 map.get(key).add(strs[i]);


        }
return new ArrayList<>(map.values());

        
    }
    
}
