package refactoring2.string;
import java.io.*;
import java.util.*;
public class Main8_2 {

    public String solution (String str) {
         char[] chs = str.toCharArray();

         StringBuilder sb = new StringBuilder();

         for(int i = 0 ; i < chs.length ; i++) {
             if(Character.isAlphabetic(chs[i])) {
                 sb.append(Character.toLowerCase(chs[i]));
             }
         }
         char[] chs2 = sb.toString().toCharArray();

         for(int i = 0 ; i < chs2.length / 2 +1 ; i++) {
             if(chs2[i] != chs2[chs2.length - i -1]) {
                 return "NO";
             }
         }
         return "YES";
    }
    public static void main (String[] args) throws Exception {
        Main8_2 m = new Main8_2();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        System.out.println(m.solution(str));
    }
}
