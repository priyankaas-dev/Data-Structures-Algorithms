package ScenarioBasedProblems;

import java.util.ArrayList;
import java.util.Arrays;

public class StockMarket{
static int maximumProfit(ArrayList<Integer>prices) {
int maxProfit=0;
int minPrice=Integer.MAX_VALUE;
for(int price:prices) {
	if(price<minPrice) {
		minPrice=price;
	}else {
	maxProfit=(Math.max(maxProfit, price-minPrice));
	}
}
return maxProfit;
}
public static void main(String[] args) {
	ArrayList<Integer> l1=new ArrayList<Integer>(Arrays.asList(98,101,66,72));
	
	System.out.println(maximumProfit(l1));
}
}


