package neetcode;

public class FindAnagram {

    public static void main(String[] args) {
        FindAnagram finder = new FindAnagram();
        String s = "anagram";
        String t = "nagaram";
        System.out.println(finder.findAnagramUsingSort(s, t)); // Output: true
    }

    boolean findAnagramUsingSort(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        java.util.Arrays.sort(sArr);
        java.util.Arrays.sort(tArr);
        return java.util.Arrays.equals(sArr, tArr);
    }

    boolean findAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;

    }
}
