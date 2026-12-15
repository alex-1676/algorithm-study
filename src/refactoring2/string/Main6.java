package refactoring2.string;

import java.io.*;
import java.util.*;


public class Main6 {
    public static void main (String[] args) throws Exception {
        Main6 m = new Main6();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        char[] chs = str.toCharArray();
        Set<Character> set = new LinkedHashSet<>();

        for(int i = 0 ; i < chs.length ; i++) {
            set.add(chs[i]);
        }
        StringBuilder sb = new StringBuilder();

        for(char c : set) {
            sb.append(c);
        }

        System.out.println(sb.toString());
    }
}
