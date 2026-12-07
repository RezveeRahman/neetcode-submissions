/**
 * 
 * @author: Rezvee Rahman
 * @date:   12/05/2026
 *
 * @vesrion: Java-21
 *
 * @description: Binary search solution my way.
 *
 */

class Solution {
    public int search(int[] nums, int target) {
        int     index;
        int     max;
        int     min;
        boolean found; /* XXX: There might be a better way than this */
        
        max = nums.length - 1;
        min = 0; 
        index = (max / 2); 
        found = false;


        while (!found) {
            if ((max - min) <= 1) {
                if (nums[min] == target) {
                    index = min;
                } else if (nums[max] == target) {
                    index = max;
                } else {
                    index = -1;
                }
                break;
            }

            if (nums[index] == target) {
                found = true;
                break;
            } else if (nums[index] > target) {
                max = index;
                index = ((min + max)/ 2);
            } else if (nums[index] < target) {
                min = index;
                index = ((min + max) / 2);
            }
        }
        return (index);
    }
}
