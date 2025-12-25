import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Repetitions {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int n = s.length();
        /**
         * 1. can use one i variable to iterate -> you don't really need to take j as you can just start the count again when a mismatch found
         * */
        int i = 0, j = 0, maxCount = 0;
        while(i < n) {
            char ch = s.charAt(i);
            int tempCount = 0;
            while(j < n && s.charAt(j) == ch) {
                j++;
                tempCount++;
            }
            maxCount = Math.max(tempCount, maxCount);
            i = j;
        }

        System.out.print(maxCount);
        br.close();
    }
}

