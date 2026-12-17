class Solution {
    public long maxProduct(int[] nums) {
        long max = Integer.MIN_VALUE;
        long max2 = Integer.MIN_VALUE;

        for(int i = 0 ; i < nums.length ; i++)
        {
            if(Math.abs(nums[i]) > max)
            {
                max2 = max; 
                max = Math.abs(nums[i]);
            }

            else if(Math.abs(nums[i]) > max2)
            {
                max2 = Math.abs(nums[i]);
            }

        }

        long pos = (long)Math.pow(10,5);
        long neg = (long)Math.pow(-10,5);

       long product = max*max2;

       if(product < 0)
       {
            return product * neg;
       }
       else
       {
            return product * pos;
       }

    }


}