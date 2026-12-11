//349 Intersección de 2 Arreglos
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] temp = new int[1001];
        int k = 0;

        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {

                    
                    boolean repetido = false;
                    for (int m = 0; m < k; m++) {
                        if (temp[m] == nums1[i]) {
                            repetido = true;
                        }
                    }

                    if (!repetido) {
                        temp[k] = nums1[i];
                        k++;
                    }
                    break;   
                }
            }
        }

        return Arrays.copyOf(temp, k);
    }
}
