public class TwoSum {
    public boolean  twoSum(int[] nums, int target) {
        int  i = 0;
        int j = nums.length - 1;
        while (i < j){
            int sum = nums[i] + nums[j];
            if (sum == target) {
                return true;
            } else if (sum > target) {
                j -= 1;
            } else {
                i += 1;
            }
        }
        return false;
                }
            }

