import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.StringTokenizer;

public class MissingNumber {
    public static void main (String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        String line1 = br.readLine();
        if(line1 == null) return;
        long n = Long.parseLong(line1.trim());

        /**
         * 1. sort the array then check for each index pos -> nlogn
         * 2. from 1 -> n check which elem is missing using Binary Search -> nlogn
         * 3. find the sun from 1 -> n then subtract the sum of all the inp elems -> n
         * 4. take a bool(in cpp)/int(0/1) array of 0s and mark the pos of elem as you take inp as 1 then find 0 marked elem -> n
         * 5. find xor of 1 -> n then xor it with all inp elem the same number will give you 0 and missing number will left in result -> n
         * */

        long totalSum = n * (n+1)/2;
        long inpSum = 0;

        String line2 = br.readLine();
        if(line2 == null) return;
        StringTokenizer st = new StringTokenizer(line2);

        for(int i = 1; i < n; i++) {
            if(st.hasMoreTokens()) {
                inpSum += Long.parseLong(st.nextToken());
            }
        }

        out.print(totalSum - inpSum);
        out.close();
    }
}

        


