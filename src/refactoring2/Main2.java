package refactoring2;

import java.io.*;
import java.util.*;

public class Main2 {
    public static void main (String[] args) throws Exception {
        Main2 m = new Main2();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        StringBuilder sb = new StringBuilder();

        str.chars().forEach(x -> {
            if(Character.isUpperCase(x)) {
                sb.append((char) Character.toLowerCase(x));
            }else {
                sb.append((char) Character.toUpperCase(x));
            }
        });

        System.out.println(sb.toString());
    }
}
