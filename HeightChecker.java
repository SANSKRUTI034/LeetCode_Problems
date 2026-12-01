class Solution {
    public int heightChecker(int[] heights) {

        int[] expected = heights.clone();

        // Selection Sort
        for(int i = 0; i < expected.length - 1; i++)
        {
            int minindex = i;

            for(int j = i + 1; j < expected.length; j++)
            {
                if(expected[j] < expected[minindex])
                {
                    minindex = j;
                }
            }

            int temp = expected[i];
            expected[i] = expected[minindex];
            expected[minindex] = temp;
        }
        int count = 0;

        for(int i = 0; i < heights.length; i++)
        {
            if(heights[i] != expected[i])
            {
                count++;
            }
        }

        return count;
    }
}