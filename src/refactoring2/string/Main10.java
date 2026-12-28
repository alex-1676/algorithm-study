package refactoring2.string;

import java.io.InputStreamReader;
import java.io.*;
import java.util.*;

public class Main10 {
    public String solution(String str) {
        char[] chs = str.toCharArray();
        int cnt = 1;
        char pre = chs[0];

        StringBuilder sb = new StringBuilder();

        for(int i = 1 ; i <chs.length ; i++) {
            if(chs[i] != pre) {
                sb.append(pre);
                if(cnt > 1) sb.append(cnt);
                cnt = 1;
                pre = chs[i];
            }else {
                cnt++;
            }
        }
        sb.append(pre);
        if(cnt > 1) sb.append(cnt);

        return sb.toString();
    }
    public static void main (String[] args) throws Exception {
        Main10 m = new Main10();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        System.out.println(m.solution(str));
    }
}
