package refactoring2.string;
import java.io.*;
import java.util.*;

public class Main9 {
    public int solution (String str) {
        char[] chs = str.toCharArray();

        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < chs.length ; i++) {
            if(Character.isDigit(chs[i])) {
                sb.append(chs[i]);
            }
        }
        return Integer.parseInt(sb.toString());
    }
    public static void main (String[] args) throws Exception {
        Main9 m = new Main9();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        System.out.println(m.solution(str));
    }
}
