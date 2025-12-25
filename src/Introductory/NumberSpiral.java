import java.io.*;
import java.util.*;

public class NumberSpiral {
    // 1. Logic is separated into its own function
    private static long solve(long row, long col) {
        long layer = Math.max(row, col);
        long result;

        if (layer % 2 == 0) {
            // Even Layer: Starts at (1, layer) and increases towards (layer, 1)
            if (row == layer) {
                result = layer * layer - col + 1;
            } else {
                result = (layer - 1) * (layer - 1) + row;
            }
        } else {
            // Odd Layer: Starts at (layer, 1) and increases towards (1, layer)
            if (col == layer) {
                result = layer * layer - row + 1;
            } else {
                result = (layer - 1) * (layer - 1) + col;
            }
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        // Fast I/O Setup
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        
        // Reading the number of test cases
        String firstLine = br.readLine();
        if (firstLine != null) {
            int t = Integer.parseInt(firstLine.trim());
            while (t-- > 0) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                long r = Long.parseLong(st.nextToken());
                long c = Long.parseLong(st.nextToken());
                
                // 2. Main only handles I/O and calls the logic function
                out.println(solve(r, c));
            }
        }
        
        out.flush();
        out.close();
    }
}
