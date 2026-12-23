package java_coding.basicDSAQuestion;

public class SellStock {
    public static void main(String [] args){
        int[] price = {7,1,3,5,2,6,4};
        System.out.println("Max Profit is : " + printProfit(price));
    }
    public static int printProfit(int[] price){
        int n = price.length;
        int maxPrice = 0;
        int minPrice= price[0];

        for(int i=0;i<n;i++){
            minPrice = Math.min(minPrice, price[i]);
            maxPrice = Math.max(maxPrice, price[i] - minPrice);
        }
        return maxPrice;
    }
}
