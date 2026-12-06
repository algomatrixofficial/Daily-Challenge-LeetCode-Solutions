class Solution {
    public int jump(int[] nums) {
    int i = 0;
    int boundary = 0;
    int maxPossibility = 0;
    int jumps = 0;

        while (i < nums.length - 1) {

            if (i + nums[i] > maxPossibility) {
                maxPossibility = i + nums[i];
            }
            if (i >= boundary) {
                jumps++;
                boundary = maxPossibility;
            }

            i++;
        }

        return jumps;
    }


}
