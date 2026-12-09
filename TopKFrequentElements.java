class Solution {
    public int[] topKFrequent(int[] nums, int k) 
    {
        HashMap <Integer , Integer> Frequency = new HashMap<>();
        

        for(int i=0 ; i<nums.length ; i++)
        {
            if(Frequency.containsKey(nums[i]))
            {
                Frequency.put(nums[i] , Frequency.get(nums[i])+1);
            }
            else
            {
                Frequency.put(nums[i] , 1);
            }
        }

        ArrayList<Map.Entry<Integer, Integer>> list =
new ArrayList<>(Frequency.entrySet());

        for(int i = 0; i < list.size(); i++)
{
    for(int j = i + 1; j < list.size(); j++)
    {
        if(list.get(i).getValue() < list.get(j).getValue())
        {
            Map.Entry<Integer, Integer> temp = list.get(i);

            list.set(i, list.get(j));

            list.set(j, temp);
        }
    }
}
int[] result = new int[k];

        for(int i = 0; i < k; i++)
        {
            result[i] = list.get(i).getKey();
        }

        return result;
    }
}