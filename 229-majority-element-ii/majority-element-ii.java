class Solution {
    public List<Integer> majorityElement(int[] nums) {
         List<Integer> result = new ArrayList<>();
         HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;

        // Step 1: Count frequency
        for (int num : nums) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Check frequency
        for (int key : map.keySet()) {

            if (map.get(key) > n / 3) {

                result.add(key);
            }
        }

        return result;
    }
}