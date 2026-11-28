package refactoring.dp;
import java.io.*;
import java.util.*;

public class Main1 {
    public int solution(int num) {
        int[] arr = new int[num];

        arr[0] = 1;
        arr[1] = 2;

        for(int i = 2 ; i < num ; i++) {
            arr[i] = arr[i-1] + arr[i-2];
        }

        return arr[num-1];
    }
    public static void main(String[] args) throws Exception{
        Main1 m = new Main1();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());

        System.out.println(m.solution(num));
    }
}
