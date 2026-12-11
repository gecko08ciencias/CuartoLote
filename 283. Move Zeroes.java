//283. Move Zeroes

class Solution {
    public void moveZeroes(int[] nums) {
        boolean HuboCambio = true;
        while(HuboCambio){
            HuboCambio = false;
            for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i] == 0 && nums[i +1] != 0){
                int aux = nums [i];
                nums[i] = nums[i+1];
                nums [i+1] = aux;
                HuboCambio = true;

            }
            }
        }
    }
}
