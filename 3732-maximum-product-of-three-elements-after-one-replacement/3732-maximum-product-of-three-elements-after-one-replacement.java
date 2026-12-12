class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        
        int max = Integer.MIN_VALUE;
        int max2 = max;

        for (int val : nums){
            int curr = Math.abs(val);
            if (curr > max){
                max2 = max;
                max = curr; 
            }
            else if(curr>max2){
                max2 = curr;
            }
            
        }

        
        
        return (long) max * max2 * 100000;
    }
}