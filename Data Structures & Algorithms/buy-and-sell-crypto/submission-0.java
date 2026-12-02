class Solution {
    public int maxProfit(int[] prices) {
        int lowestPrice = prices[0];
        int bestProfit =0;
        for(int todayPrice:prices){
            
            if(todayPrice<lowestPrice){
                lowestPrice =todayPrice;
            }else{
                int todaysProfit = todayPrice-lowestPrice;
                if(todaysProfit>bestProfit){
                    bestProfit=todaysProfit;
                }
            }
            
        }
        return bestProfit;
    }
}
