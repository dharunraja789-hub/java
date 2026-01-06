package basics;

import java.util.*;

public class MaxSumOfElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int maxSum = Integer.MIN_VALUE;
        int rowIndex = 0;

        for (int i = 0; i < rows; i++) {
            int rowSum = 0;
            for (int j = 0; j < cols; j++) {
                rowSum += arr[i][j];
            }

            if (rowSum > maxSum) {
                maxSum = rowSum;
                rowIndex = i;
            }
        }

        System.out.println(rowIndex);
    }
}

