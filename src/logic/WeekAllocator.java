package logic;

import entity.WorkItem;
import java.util.List;

public class WeekAllocator {

    public int calculateOptimalRevenue(List<WorkItem> workList) {

        int n = workList.size();
        int maxDays = 5;

        int[][] dp = new int[n + 1][maxDays + 1];

        for (int i = 1; i <= n; i++) {

            WorkItem item = workList.get(i - 1);

            for (int d = 1; d <= maxDays; d++) {

                // Skip work
                dp[i][d] = dp[i - 1][d];

                // Take work if deadline allows
                if (item.getDeadline() >= d) {
                    dp[i][d] = Math.max(
                            dp[i][d],
                            dp[i - 1][d - 1] + item.getRevenue()
                    );
                }

                // Carry forward previous day revenue
                dp[i][d] = Math.max(dp[i][d], dp[i][d - 1]);
            }
        }

        // Print DP table
        System.out.println("\nDP TABLE (Rows = Tasks, Columns = Days)");
        for (int i = 0; i <= n; i++) {
            for (int d = 0; d <= maxDays; d++) {
                System.out.print(dp[i][d] + "\t");
            }
            System.out.println();
        }

        return dp[n][maxDays];
    }
}