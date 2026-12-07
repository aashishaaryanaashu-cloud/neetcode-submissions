class Solution {
    public boolean hasDuplicate(int[] nums) {
        java.util.HashSet<Integer> set = new java.util.HashSet<>();

        for (int num : nums) {
            if (!set.add(num)) {
                return true;
            }
        }

        return false;
    }
}