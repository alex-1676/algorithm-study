package refactoring.greedy;
import java.io.*;
import java.util.*;

public class Main7 {
    static List<int[]> list;
    static int[] arr;
    static int num;
    static int line_cnt;


    public static int find(int v) {
        if(v == arr[v]) return v;
        return arr[v] = find(arr[v]);
    }
    public static boolean union(int a , int b) {
        int fa = find(a);
        int fb = find(b);
        if(fa != fb) {
            arr[fa] = fb;
            return true;
        }
        return false;
    }
    public int solution () {
        int result = 0;


        for(int[] block : list) {
            int start = block[0];
            int end = block[1];
            int line = block[2];

            if(union(start , end)) {
                result += line;
            }
        }

        return result;
    }
    public static void main(String[] args)throws Exception {
        Main7 m = new Main7();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        num = Integer.parseInt(st.nextToken());
        line_cnt = Integer.parseInt(st.nextToken());

        list = new ArrayList<>();
        for(int i = 0 ; i < line_cnt ; i++) {
            StringTokenizer st2 = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st2.nextToken());
            int end = Integer.parseInt(st2.nextToken());
            int line = Integer.parseInt(st2.nextToken());
            list.add(new int[]{start,end,line});
        }

        list.sort((a,b) -> a[2] - b[2]);

        arr = new int[num + 1];
        for(int i = 0 ; i < num ; i++) {
            arr[i] = i;
        }

        System.out.println(m.solution());
    }

}
