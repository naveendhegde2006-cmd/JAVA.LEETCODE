class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) 
    {
        while (x < 100) {
            int time = x < 70 ? fastRate : slowRate;

            if (t < time) {
                break;
            }

            t -= time;
            x++;
        }

        return x;
    }
}