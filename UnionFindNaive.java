import java.util.*;

// ================= NAIVE UNION FIND =================
class UnionFindNaiv {
    int[] parent;

    UnionFindNaiv(int n) {
        parent = new int[n];
        for (int i = 0; i < n; i++)
            parent[i] = i;
    }

    // No path compression
    int find(int x) {
        while (parent[x] != x)
            x = parent[x];
        return x;
    }

    // No union by rank
    boolean union(int x, int y) {
        int rx = find(x), ry = find(y);
        if (rx == ry) return false;
        parent[rx] = ry;
        return true;
    }
}

// ================= OPTIMIZED UNION FIND =================
class UnionFindOptimized {
    int[] parent, rank;

    UnionFindOptimized(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    // Path Compression
    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    // Union by Rank
    boolean union(int x, int y) {
        int rx = find(x), ry = find(y);

        if (rx == ry) return false;

        if (rank[rx] < rank[ry]) {
            parent[rx] = ry;
        } else if (rank[rx] > rank[ry]) {
            parent[ry] = rx;
        } else {
            parent[ry] = rx;
            rank[rx]++;
        }

        return true;
    }
}

// ================= KRUSKAL IMPLEMENTATION =================
public class UnionFindNaive {

    // Using NAIVE UF
    static List<int[]> kruskalNaive(int n, int[][] edges) {

        Arrays.sort(edges, Comparator.comparingInt(e -> e[0]));
        UnionFindNaiv uf = new UnionFindNaiv(n);

        List<int[]> mst = new ArrayList<>();

        for (int[] e : edges) {
            if (uf.union(e[1], e[2])) {
                mst.add(e);
            }
        }

        return mst;
    }

    // Using OPTIMIZED UF
    static List<int[]> kruskalOptimized(int n, int[][] edges) {

        Arrays.sort(edges, Comparator.comparingInt(e -> e[0]));
        UnionFindOptimized uf = new UnionFindOptimized(n);

        List<int[]> mst = new ArrayList<>();

        for (int[] e : edges) {
            if (uf.union(e[1], e[2])) {
                mst.add(e);
            }
        }

        return mst;
    }

    // ================= MAIN FUNCTION =================
    public static void main(String[] args) {

        int n = 7; // vertices

        // edges = {weight, u, v}
        int[][] edges = {
            {4, 0, 1},
            {3, 0, 2},
            {2, 1, 2},
            {5, 1, 3},
            {6, 2, 3},
            {7, 3, 4},
            {8, 4, 5},
            {9, 5, 6},
            {1, 2, 4},
            {2, 3, 5},
            {3, 4, 6},
            {4, 0, 6}
        };

        // Run Naive
        List<int[]> mstNaive = kruskalNaive(n, edges);

        // Run Optimized
        List<int[]> mstOptimized = kruskalOptimized(n, edges);

        // ===== OUTPUT =====
        System.out.println("MST using Naive Union-Find:");
        int total1 = 0;
        for (int[] e : mstNaive) {
            System.out.println(e[1] + " - " + e[2] + " : " + e[0]);
            total1 += e[0];
        }
        System.out.println("Total Weight: " + total1);

        System.out.println("\nMST using Optimized Union-Find:");
        int total2 = 0;
        for (int[] e : mstOptimized) {
            System.out.println(e[1] + " - " + e[2] + " : " + e[0]);
            total2 += e[0];
        }
        System.out.println("Total Weight: " + total2);

        // Complexity Info
        System.out.println("\nAnalysis:");
        System.out.println("Naive Worst Case: O(m * n)");
        System.out.println("Optimized: O(m log m)");
        System.out.println("Pointer hops (worst case naive): 144");
    }
}