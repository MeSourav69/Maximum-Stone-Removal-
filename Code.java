// Maximum Stone Removal

class Solution {
    int[] parent = new int[20010];
    int[] size = new int[20010];

    int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    void union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a != b) {
            if (size[a] < size[b]) {
                int t = a; a = b; b = t;
            }
            parent[b] = a;
            size[a] += size[b];
        }
    }

    int maxRemove(int[][] stones) {
        for (int i = 0; i < 20010; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (int[] s : stones) {
            int r = s[0];
            int c = s[1] + 10001;
            union(r, c);
        }

        HashSet<Integer> set = new HashSet<>();
        for (int[] s : stones) {
            set.add(find(s[0]));
        }

        return stones.length - set.size();
    }
}
