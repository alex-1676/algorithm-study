package refactoring2.string;

import java.io.*;
import java.util.*;

public class Main3 {
    public static void main (String[] args) throws Exception{
        Main3 m = new Main3();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] str = br.readLine().split(" ");

        String result = Arrays.stream(str).max(Comparator.comparingInt(x -> x.length())).orElse(" ");
        System.out.println(result);
    }
}
