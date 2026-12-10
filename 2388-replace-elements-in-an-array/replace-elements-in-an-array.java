class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform operations
        for (int i = 0; i < operations.length; i++) {
            int x = operations[i][0];
            int y = operations[i][1];

            int index = map.get(x);

            nums[index] = y;

            map.remove(x);
            map.put(y, index);
        }

        return nums;
    }
}