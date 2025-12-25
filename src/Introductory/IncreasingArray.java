import java.io.BufferedReader;
import java.io.InputStreamReader;


public class IncreasingArray {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line1 = br.readLine();
        String line2 = br.readLine();

        /**
         * one tough variation of this problem is if the value of elem may inc/dec 
         * */

        int n = Integer.parseInt(line1);
        String[] s = line2.split(" ");
        int[] arr = new int[s.length];

        for(int i = 0; i < s.length; i++) {
            arr[i] = Integer.parseInt(s[i]);
        }
        
        long moves = 0;
        for(int i = 0; i < arr.length-1; i++) {
            if(arr[i] > arr[i+1]) {
                int temp = arr[i] - arr[i+1];
                moves += temp;
                arr[i+1] = arr[i];
            }
        }
        System.out.print(moves);
        br.close();
    }
}
