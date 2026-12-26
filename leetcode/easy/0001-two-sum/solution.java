class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> seen = new HashMap<>();

        for(int i = 0 ; i < nums.length; i++){
            int comple = target - nums[i];
            if(seen.containsKey(comple)){
                return new int[] {seen.get(comple), i};
            }
            seen.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
}