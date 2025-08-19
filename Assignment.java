public class Assignment{
    static int[][] cost = {
        {9, 2, 7},
        {6, 4, 3},
        {5, 8, 1}
    };

    static int n = cost.length;
    static boolean[] visited = new boolean[n];
    static int minCost = Integer.MAX_VALUE;

    public static void main(String[] args) {
        solve(0, 0);
        System.out.println("Minimum Assignment Cost: " + minCost);
    }

    static void solve(int worker, int currentCost) {
        if (worker == n) {
            minCost = Math.min(minCost, currentCost);
            return;
        }

        for (int job = 0; job < n; job++) {
            if (!visited[job]) {
                visited[job] = true;
                solve(worker + 1, currentCost + cost[worker][job]);
                visited[job] = false;
            }
        }
    }
}
