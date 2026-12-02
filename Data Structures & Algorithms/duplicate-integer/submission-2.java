class Solution {
    public boolean hasDuplicate(int[] nums) {
        // * We can make use of set
        Set<Integer> set = new HashSet<>();

        for (var n : nums){
            if (set.contains(n)){
                return true;
            }

            set.add(n);
        }

        return false;
    }
}