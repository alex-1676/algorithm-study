package refactoring.dp;
import java.io.*;
import java.util.*;
//넓이 높이 무게
//5
//25 3 4
//4 4 6
//9 2 3
//16 2 5
//1 5 2

//12654
//76832
public class Main4 {
    static int[][]arr;

    public int solution (int size) {

        int[] height = new int[size];

        for(int i = 0 ; i < size ; i++) {
            height[i] = arr[i][1];
            for(int j = 0 ; j < i ; j++) {
                if(arr[i][2] < arr[j][2]) {
                    height[i] = Math.max(height[i] , height[j] + arr[i][1]);
                }
            }
        }

        return Arrays.stream(height).max().getAsInt();

    }
    public static void main(String[] args) throws Exception{
        Main4 m = new Main4();
        BufferedReader br  = new BufferedReader(new InputStreamReader(System.in));
       int size = Integer.parseInt(br.readLine());
       arr = new int[size][3];
       for(int i = 0 ; i < size ; i++) {
           StringTokenizer st = new StringTokenizer(br.readLine());
           for(int j = 0 ; j < 3 ; j++) {
               arr[i][j] = Integer.parseInt(st.nextToken());
           }
       }
       Arrays.sort(arr,(a,b) -> b[0] - a[0]);
       System.out.println(m.solution(size));
    }
}
