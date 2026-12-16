
import java.util.Scanner;

public class Main {
    public static int longestValidParentheses(String s) {
        int n = s.length();
        int[] dp = new int[n];
        int maxLength = 0;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == ')') {
                if (s.charAt(i - 1) == '(') {
                    dp[i] = 2;
                    if (i >= 2) {
                        dp[i] += dp[i - 2];
                    }
                } else {
                    int previous = dp[i - 1];
                    int openIndex = i - previous - 1;

                    if (openIndex >= 0 &&
                        s.charAt(openIndex) == '(') {
                        dp[i] = previous + 2;

                        if (openIndex > 0) {
                            dp[i] += dp[openIndex - 1];
                        }
                    }
                }

                maxLength = Math.max(maxLength, dp[i]);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.hasNextLine() ? sc.nextLine() : "";

        System.out.println(longestValidParentheses(s));

        sc.close();
    }
}
