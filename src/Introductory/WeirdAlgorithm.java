import java.io.BufferedReader;
import java.io.InputStreamReader;

public class WeirdAlgorithm {
     public static void main (String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine().trim());
        
        while(n != 1) {
            System.out.print(n + " ");
            if((n & 1) == 1) n = 3*n + 1; // odd
            else n = n/2;                // even
        }

        System.out.print(1);
        br.close();
    }
}
