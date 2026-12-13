package refactoring2.string;
import java.io.*;
import java.util.*;
public class Main5 {
    public String solution (String str) {
        char[] chs = str.toCharArray();
        Deque<Character> deque = new ArrayDeque<>();

        for(int i = 0 ; i < chs.length ; i++) {
            if(Character.isAlphabetic(chs[i])) {
                deque.offerLast(chs[i]);
            }
        }

        for(int i = 0 ; i < chs.length ; i++) {
            if(Character.isAlphabetic(chs[i])) {
                chs[i] = deque.pollLast();
            }
        }
        return new String(chs);
    }
    public static void main (String[] args) throws Exception {
        Main5 m = new Main5();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        System.out.println(m.solution(str));
    }
}
