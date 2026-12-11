class Solution {
    public void rotate(int[] nums, int k)
    {
          if(nums.length == 0)
            return;

        k = k % nums.length;
        int index =0;
        int [] result = new int[nums.length];

        for(int i =nums.length - k ; i<nums.length ; i++)
        {
            result[index] = nums[i];
            index++;
        }    

        for(int j=0 ; j<nums.length-k ; j++)
        {
            result[index] = nums[j];
            index++;
            
        }

        for(int i = 0; i < nums.length; i++)
        {
        nums[i] = result[i];

        }
    }
}