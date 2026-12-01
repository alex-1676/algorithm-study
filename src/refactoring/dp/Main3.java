package refactoring.dp;
import java.io.*;
import java.util.*;

public class Main3 {
    static int[] arr;

    public int solution (int size) {
        int[] dp = new int[size];


        for(int i = 1 ; i < size; i++) {
            dp[i] = 1;
            for(int j = 0 ; j < i ; j++) {
                if(arr[i] > arr[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        return Arrays.stream(dp).max().getAsInt();
    }
    public static void main(String[] args) throws Exception{
        Main3 m = new Main3();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int size = Integer.parseInt(br.readLine());
        arr=  new int[size];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0 ; i < size ; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        System.out.println(m.solution(size));
    }
}
