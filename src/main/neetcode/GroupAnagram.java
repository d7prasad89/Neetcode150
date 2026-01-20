package neetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagram {

    public static void main(String[] args) {
        GroupAnagram ga = new GroupAnagram();
        String[] input = {"act","pots","tops","cat","stop","hat"};
        List<List<String>> result = ga.groupAnagrams(input);
        System.out.println(result);
    }

    public List<List<String>> groupAnagrams(String[] strs)
    {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sortedStr = new String(charArray);

            map.putIfAbsent(sortedStr, new java.util.ArrayList<>());
            map.get(sortedStr).add(str);
        }

        return new java.util.ArrayList<>(map.values());
    }
}
