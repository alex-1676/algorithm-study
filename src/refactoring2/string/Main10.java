package refactoring2.string;
import java.io.*;
import java.util.*;

public class Main10 {
    public String solution (String str , String ch) {
        char[] chs = str.toCharArray();

        char standard = ch.charAt(0);
        int[] nums = new int[chs.length];

        int distant = chs.length+1;

        for(int i = 0 ; i < chs.length ; i++) {
            if(chs[i] == standard) {
                distant = 0;
            }
            nums[i] = distant++;
        }
        distant = chs.length + 1;

        for(int i = chs.length -1 ; i >= 0 ; i--) {
            if(chs[i] == standard) {
                distant = 0;
            }
            nums[i] = Math.min(distant++, nums[i]);
        }

        StringBuilder sb = new StringBuilder();
        for(int m : nums) {
            sb.append(m).append(" ");
        }
        return sb.toString().trim();
    }
    public static void main (String[] args) throws Exception {
        Main10 m = new Main10();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
         String[] str2 = str.split(" ");

        System.out.println(m.solution(str2[0] , str2[1]));
    }
}
