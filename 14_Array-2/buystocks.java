public class buystocks {
    public static int buyAndSellStocks(int prices[]) {
        int buyprice = Integer.MAX_VALUE;
        int Maxprofit = 0;

        for(int i=0; i<prices.length; i++){
            if(buyprice<prices[i]){  //
                int profit = prices[i]-buyprice;
                Maxprofit = Math.max(Maxprofit, profit);
            }else{
                buyprice = prices[i]; //mtlb buy wali price badi thi, usse Aaj ke price se update kro
            }                     //i=0 ke liye direct else cond true hogi
        }
        return Maxprofit;
    }

    public static void main(String[] args) {
        int prices[] = {7, 1, 5, 3, 6, 4};
    
        System.err.println("Max Profit is : "+ buyAndSellStocks(prices));
    }
}