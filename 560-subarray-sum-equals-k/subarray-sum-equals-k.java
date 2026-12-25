class Solution {
    public int subarraySum(int[] a, int k) {
        int c = 0, s = 0;
        Map<Integer, Integer> m = new HashMap<>();
        m.put(0, 1);
        for (int n : a) {
            s += n;
            c += m.getOrDefault(s - k, 0);
            m.put(s, m.getOrDefault(s, 0) + 1);
        }
        return c;
    }
}
