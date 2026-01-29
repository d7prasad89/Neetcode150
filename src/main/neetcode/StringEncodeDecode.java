package neetcode;

import java.util.ArrayList;
import java.util.List;

public class StringEncodeDecode {

    public static void main(String[] args) {
        StringEncodeDecode sed = new StringEncodeDecode();
        List<String> input = new ArrayList<>();
        input.add("hello");
        input.add("world");
        String encoded = sed.encode(input);
        System.out.println("Encoded: " + encoded);
        List<String> decoded = sed.decode(encoded);
        System.out.println("Decoded: " + decoded);
    }
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str: strs) {
            sb.append(str.length())
                    .append("#")
                    .append(str);
        }
        return sb.toString();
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
