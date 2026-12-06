package refactoring2;

import java.io.*;
import java.sql.SQLOutput;
import java.util.*;
public class Main1 {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        char ch = br.readLine().toLowerCase().charAt(0);
        String str2 = str.toLowerCase();

        long result = str2.chars().filter(x -> x == ch).count();
        System.out.println(result);
    }
}
