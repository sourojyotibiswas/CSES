import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // Handle potential empty input or multiple spaces
        String input = br.readLine();
        if (input == null || input.isEmpty()) return;
        int n = Integer.parseInt(input.trim());

        // 1. Base Case: 2 and 3 have no valid permutations
        // (Note: 1 is valid as [1])
        if (n == 2 || n == 3) {
            System.out.println("NO SOLUTION");
            return;
        }

        // 2. Efficient Construction
        // We use StringBuilder to collect the answer and print once
        StringBuilder sb = new StringBuilder();

        // Standard strategy: Print all Even numbers then all Odd numbers
        // This ensures the difference is at least 2 (except at the junction)
        
        // Evens: 2, 4, 6...
        for (int i = 2; i <= n; i += 2) {
            sb.append(i).append(" ");
        }
        
        // Odds: 1, 3, 5...
        for (int i = 1; i <= n; i += 2) {
            sb.append(i).append(" ");
        }

        // 3. Final Output
        System.out.println(sb.toString().trim());
    }
}
