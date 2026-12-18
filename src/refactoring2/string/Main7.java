package refactoring2.string;

import java.io.*;
import java.util.*;

public class Main7 {
    public String solution(char[] chs) {
        for (int i = 0; i < chs.length / 2 ; i++) {
            if (chs[i] != chs[chs.length - 1 - i]) {
                return "NO";
            }
        }
        return "YES";
    }

    public static void main(String[] args) throws Exception {
        Main7 m = new Main7();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        char[] chs = str.toLowerCase().toCharArray();

        System.out.println(m.solution(chs));

    }
}
