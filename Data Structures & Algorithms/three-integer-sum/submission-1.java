class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> uniqueRes = new HashSet<>();
        // Store the last index of each number so duplicate values still have a valid third index
        Map<Integer, Integer> lastIndex = new HashMap<>();
        for (int idx = 0; idx < nums.length; idx++) {
            lastIndex.put(nums[idx], idx);
        }

        for (int i = 0; i < nums.length - 1; i++) {
            // Skip duplicate starting values to cut redundant work (especially on many 0s)
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < nums.length; j++) {
                int target = -(nums[i] + nums[j]);
                Integer k = lastIndex.get(target);

                if (k != null && k != i && k != j) {
                    List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
                    Collections.sort(triplet);
                    uniqueRes.add(triplet);
                }
            }
        }

        return new ArrayList<>(uniqueRes);
    }
}