class Solution {
    public int findNumbers(int[] nums) {

        //This method is by first converting to string then string length then checking the length by even number
        int count=0;
        for(int i=0 ; i<nums.length;i++){
            String s = Integer.toString(nums[i]);
            if(s.length() % 2==0){
                count++;
            }
        }
        return count;
    }
}