class Solution {
    public int findNumbers(int[] nums) {

        //This method is by first converting to string then string length then checking the length by even number
        // int count=0;
        // for(int i=0 ; i<nums.length;i++){
        //     String s = Integer.toString(nums[i]);
        //     if(s.length() % 2==0){
        //         count++;
        //     }
        // }
        // return count;
        
        int count=0;
        for(int num=0; num<nums.length; num++){
            if(even(nums[num])){
                count++;
            }
        }
        return count;


        
    }
    static boolean even(int num){
        int numofdigits = digits(num);
        if(numofdigits %2 ==0){
            return true;
        }
        return false;
    }
    //count number of digits
    static int digits(int num){
        if(num<0){
            num = num*-1;
        }
        if(num==0){
            return 1;
        }
        int count=0;
        while(num>0){
            count++;
            num = num/10;
        }
        return count;
    }
    
}