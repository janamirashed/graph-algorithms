package graphs.util;

// util needed for Kruskal's algorithm (disjoint set union)
public class UnionFind {
    // parent array to store the parent of each element
    private int[] parent;
    // rank array to store the rank of each element
    private int[] rank;

    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];

        // initially, each element is in its own set (its own parent) why?
        // because we haven't done any unions yet!!!
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    // find the root/rep of the set that x belongs to
    // uses path compression for optimization
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // how does union happen??
    // suppose we have two sets to merge: i.e. rootx and rooty
    // if rank[rootX] is less than rank[rootY], then the new root is rootY
    // if rank[rootX] is greater than rank[rootY], then the new root is rootX
    // if rank[rootX] == rank[rootY], then the new root is rootX and rank of rootX
    // increases by 1
    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }

    // check if two elements are in the same set
    // i.e. check if they have the same root / rep
    public boolean isConnected(int x, int y) {
        return find(x) == find(y);
    }
}