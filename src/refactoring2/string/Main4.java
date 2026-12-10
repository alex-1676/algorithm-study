package refactoring2.string;
import java.io.*;
import java.util.*;

public class Main4 {
    public static void main(String[] args) throws Exception{
        Main4 m = new Main4();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int size = Integer.parseInt(br.readLine());
        String[] str = new String[size];

        for(int i = 0 ; i < size ; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            char[] chs = st.nextToken().toCharArray();
            int temp_size = chs.length-1;
            for(int j = 0 ; j < chs.length / 2 + 1 ; j++) {
                char temp = chs[j];
                chs[j] = chs[temp_size-j];
                chs[temp_size-j] = temp;
            }
            str[i] = new String(chs);
        }
        for(int i = 0 ; i < size ; i++) {
            System.out.println(str[i]);
        }
    }
}
