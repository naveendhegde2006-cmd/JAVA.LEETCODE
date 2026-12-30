
class Solution {
    public String kthDistinct(String[] arr, int k) {
        int z = 0;

        for (int i = 0; i < arr.length; i++) {
            int freq = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i].equals(arr[j])) {
                    freq++;
                }
            }

            if (freq == 1) {
                z++;

                if (z == k)
                    return arr[i];
            }
        }

        return "";
    }
}
