class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        int res = 0;
        int sum = 0;
        HashMap<Integer, Integer> f = new HashMap<>();
        f.put(0, 1);

        for(int i=0; i<n; i++) {
            sum += nums[i];
            int rem = sum % k;
            if(rem < 0) {
                rem = rem + k;
            }
            int freq = f.getOrDefault(rem, 0);
            res += freq;
            int oldFreq = f.getOrDefault(rem, 0);
            int newFreq = oldFreq + 1;
            f.put(rem, newFreq);
        }
        return res;
    }
}