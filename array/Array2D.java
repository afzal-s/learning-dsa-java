package com.datastructurealgorithms.array;

public class Array2D {
    public static void main(String[] args) {
        int[][] accounts = {{1,2,3},{3,2,1},{2,3,56,7}};

        Array2D array2D = new Array2D();
        int result = array2D.maximumWealth(accounts);

        System.out.println(result);
    }

    /**
    public int maximumWealth(int[][] accounts) {
        int totalBalance = Integer.MIN_VALUE;

        for (int person = 0; person < accounts.length; person++) {
            int currentBalance = 0;

            for (int account = 0; account < accounts[person].length; account++) {
                currentBalance += accounts[person][account];
            }

            if (currentBalance > totalBalance) {
                totalBalance = currentBalance;
            }
        }
        return totalBalance;
    }
     **/

    public int maximumWealth(int[][] accounts) {
        int totalBalance = Integer.MIN_VALUE;

        for (int[] ints : accounts) {
            int currentBalance = 0;

            for (int anInt : ints) {
                currentBalance += anInt;
            }

            if (currentBalance > totalBalance) {
                totalBalance = currentBalance;
            }
        }
        return totalBalance;
    }
}
