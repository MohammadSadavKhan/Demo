package com.example.demo1.ZLogicalProgram;

import java.util.stream.IntStream;

//https://chatgpt.com/g/g-p-692aa885f10c81918223ece9754d5692-logical-program/c/6a0da413-7d60-8324-8d54-5cb370e39f34
public class Test122 {

	public static int maxProfit1(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {

            // Update minimum buying price
            if (price < minPrice) {
                minPrice = price;
            }

            // Calculate current profit
            int profit = price - minPrice;

            // Update maximum profit
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }
	
	public static int maxProfit2(int[] prices) {

        int[] minPrice = {Integer.MAX_VALUE};
        int[] maxProfit = {0};

        IntStream.of(prices).forEach(price -> {

            // Update minimum price
            minPrice[0] = Math.min(minPrice[0], price);

            // Calculate profit
            maxProfit[0] = Math.max(maxProfit[0], price - minPrice[0]);
        });

        return maxProfit[0];
    }

    public static void main(String[] args) {

//        int[] prices = {7, 1, 5, 3, 6, 4};
    	int[] prices = {1,2,3,1,2,3,7, 1, 5, 3, 6, 4};

        System.out.println("Maximum Profit: " + maxProfit1(prices));

        System.out.println("Maximum Profit: " + maxProfit2(prices));
    }
}