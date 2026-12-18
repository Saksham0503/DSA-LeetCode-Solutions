class Solution {
    public int[] twoSum(int[] nums, int target) { 
        int[] ans = new int[2];
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++) {
           int curr = nums[i];
           int x = target - curr;
           if(map.containsKey(x)) {
             return new int[]{map.get(x),i};
           }
           map.put(nums[i],i);

        }  
        return new int[]{-1,-1};
    }
}