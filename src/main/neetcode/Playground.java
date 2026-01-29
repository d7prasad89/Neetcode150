package neetcode;

import java.util.*;

public class Playground {

    public static void main(String[] args) {
        String sbString = "5#hello5#world";
        Playground playground = new Playground();
        List<String> decodedList = playground.decode(sbString);
        System.out.println(decodedList); // Output: [hello, world]
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<String>();
        int i = 0;
        while (i < str.length()) {
            int j = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, j));
            i = j + 1;
            list.add(str.substring(i, i + length));
            i += length;
        }
        return list;
    }

}
