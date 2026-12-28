class Solution {
    public List<List<Integer>> combine(int n, int k) {
        return fun(1, n, k, new ArrayList<>());
    }
    // This is the standard backtracking approach
    static List<List<Integer>> fun(int start, int n, int k, ArrayList<Integer> p) {

        // base condition
        if (p.size() == k) {
            List<List<Integer>> list = new ArrayList<>();
            list.add(new ArrayList<>(p));
            return list;
        }

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = start; i <= n; i++) {
            p.add(i);

            ans.addAll(fun(i + 1, n, k, p));

            p.remove(p.size() - 1);
        }

        return ans;
    }
}