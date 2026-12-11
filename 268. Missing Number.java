//268. Missing Number
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sumatoria = n*(n+1)/2;
        int suma = 0;
        for(int i = 0; i< nums.length; i++){
          suma =  suma + nums[i];
        }
        return sumatoria - suma; 
    }
}
