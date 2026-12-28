class Solution {
    public int maximumWealth(int[][] accounts) {
        int ans = Integer.MIN_VALUE;
        //person = row
        //account = column
        for(int person=0 ; person<accounts.length;person++){
            int money=0;
             for(int account =0; account < accounts[person].length; account++){
                    money = money+ accounts[person][account];
             }
             
             if(money>ans){
                ans=money;
             }
             
        }

            return ans;

    }
}