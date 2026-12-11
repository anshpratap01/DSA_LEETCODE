class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int i = 0; i<nums.length;i++){
            mp.put(nums[i],i);
        }

        for(int i = 0; i<operations.length;i++){
            int old = operations[i][0];
            int new1 = operations[i][1];

            int idx = mp.get(old);
            nums[idx] = new1;
            mp.remove(old);
            mp.put(new1,idx);

        }
        return nums;
        
    }
}