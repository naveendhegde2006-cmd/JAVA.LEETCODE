class Solution {
    public int secondHighest(String s)
     {
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                int z=s.charAt(i)-'0';
                if(!list.contains(z))
                list.add(z);
            }
        }
        Collections.sort(list);
        if(list.size()>1)
        return list.get(list.size()-2);
        return -1;
    }
}