class Solution {
    public List<Integer> grayCode(int n) {
        int total = 1 << n;
        List<Integer> ans = new ArrayList<>(total);
        for (int i = 0; i < total; i++) {
            int gray = i ^ (i >> 1); //this will shift the one bits at a time that we want and doing xor to the i we have the only one bit differnt number
            ans.add(gray);
        }
        return ans;
    }
}