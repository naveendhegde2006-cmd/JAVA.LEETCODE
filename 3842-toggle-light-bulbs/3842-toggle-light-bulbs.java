class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        int[] freq=new int[101];
        List<Integer> list=new ArrayList<>();
        for(int i:bulbs)
        {
            freq[i]++;
        }
        for(int i=0;i<freq.length;i++)
        {
            if(freq[i]%2==1)
            list.add(i);
        }
        return list;
    }
}