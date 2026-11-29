package refactoring.dp;
import java.io.*;
import java.util.*;

public class Main2 {

    public int solution (int num) {
        int[] arr = new int[num+1];
        arr[0] = 1;
        arr[1] = 2;

        for(int i = 2 ; i <= num ; i++) {
            arr[i] = arr[i-1] + arr[i-2];
        }

        return arr[num];
    }
    public static void main (String[] args) throws Exception{
        Main2 m = new Main2();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        System.out.println(m.solution(num));
    }
}
