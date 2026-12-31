class Solution {
    public int maxProfit(int[] prices) {

        int profit = 0;

        int buy = -1;
        for(int price:prices){
            if(buy==-1 || price<buy) buy = price;
            else {
                profit += price-buy;
                buy = price;
            }
            
        }

        return profit;
        
    }
}