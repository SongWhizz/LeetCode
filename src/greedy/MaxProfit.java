package greedy;

import java.util.Map;

public class MaxProfit {

    public int maxProfit(int[] prices){
        int minPrice = prices[0];
        int ans = 0;
        for (int price : prices) {
            ans = Math.max(minPrice, price-minPrice);
            if (price < minPrice){
                minPrice = price;
            }
        }
        return ans;
    }
}
