package refactoring2.string;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main8 {
    public String solution (String str) {
        char[] chs = str.chars().filter(x -> Character.isAlphabetic(x))
                .map(x -> Character.toLowerCase(x))
                .mapToObj(x -> String.valueOf((char)x))
                .collect(Collectors.joining())
                .toCharArray();

        for(int i = 0 ; i < chs.length/2 + 1 ; i++) {
            if(chs[i] != chs[chs.length-1-i]) {
                return "NO";
            }
        }
        return "YES";
    }
    public static void main( String[] args) throws Exception {
        Main8 m = new Main8();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        System.out.println(m.solution(str));
    }
}
