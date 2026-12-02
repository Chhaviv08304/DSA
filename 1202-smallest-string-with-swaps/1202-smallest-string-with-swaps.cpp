
class Solution {
public:
    vector<int> parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void unite(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }

    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        int n = s.size();

        // Step 1: Initialize parent
        parent.resize(n);
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 2: Connect the given indices
        for (auto &p : pairs) {
            unite(p[0], p[1]);
        }

        // Step 3: Group characters by component
        unordered_map<int, priority_queue<char, vector<char>, greater<char>>> mp;

        for (int i = 0; i < n; i++) {
            int root = find(i);
            mp[root].push(s[i]);
        }

        // Step 4: Build lexicographically smallest string
        for (int i = 0; i < n; i++) {
            int root = find(i);

            s[i] = mp[root].top();
            mp[root].pop();
        }

        return s;
    }
};
