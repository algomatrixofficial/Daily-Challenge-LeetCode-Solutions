
class Solution {
    public void sortColors(int[] nums) {

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        // Continue until all unknown elements are processed
        while (mid <= high) {

            if (nums[mid] == 0) {

                // Move zero to the beginning
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;

                low++;
                mid++;

            } else if (nums[mid] == 1) {

                // One is already in the correct middle region
                mid++;

            } else {

                // Move two to the end
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;

                high--;

                // Do not increment mid here.
                // The swapped-in element has not been examined yet.
            }
        }
    }
}
